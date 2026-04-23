package com.counselor.qualify.service;

import com.counselor.qualify.dto.AuthResponse;
import com.counselor.qualify.dto.LoginRequest;
import com.counselor.qualify.dto.RegisterRequest;
import com.counselor.qualify.entity.AppUser;
import com.counselor.qualify.entity.CounselorProfile;
import com.counselor.qualify.entity.Role;
import com.counselor.qualify.entity.VerificationStatus;
import com.counselor.qualify.error.ApiException;
import com.counselor.qualify.repository.AppUserRepository;
import com.counselor.qualify.repository.CounselorProfileRepository;
import com.counselor.qualify.security.JwtService;
import java.util.Set;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AuthService {

    private final AppUserRepository userRepository;
    private final CounselorProfileRepository profileRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    public AuthService(
            AppUserRepository userRepository,
            CounselorProfileRepository profileRepository,
            PasswordEncoder passwordEncoder,
            JwtService jwtService) {
        this.userRepository = userRepository;
        this.profileRepository = profileRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
    }

    @Transactional
    public AuthResponse register(RegisterRequest req) {
        String username = req.getUsername().trim();
        if (userRepository.existsByUsername(username)) {
            throw ApiException.conflict("用户名已存在");
        }
        if (req.getRole() == Role.ADMIN) {
            throw ApiException.forbidden("管理员账号不允许通过注册创建");
        }
        if (req.getRole() != Role.USER && req.getRole() != Role.COUNSELOR) {
            throw ApiException.badRequest("仅支持用户或咨询师注册");
        }

        validateWeakPassword(username, req.getPassword());

        AppUser u = new AppUser();
        u.setUsername(username);
        u.setPassword(passwordEncoder.encode(req.getPassword()));
        u.setRole(req.getRole());
        u.setEnabled(true);
        userRepository.save(u);

        if (req.getRole() == Role.COUNSELOR) {
            CounselorProfile p = new CounselorProfile();
            p.setUser(u);
            p.setDisplayName(username);
            p.setVerificationStatus(VerificationStatus.UNVERIFIED);
            profileRepository.save(p);
        }

        String token = jwtService.generateToken(u);
        return new AuthResponse(token, u.getId(), u.getUsername(), u.getRole());
    }

    private void validateWeakPassword(String username, String password) {
        if (password == null) {
            throw ApiException.badRequest("密码不能为空");
        }
        String p = password.trim();
        if (p.length() < 8) {
            throw ApiException.badRequest("密码过于简单：长度至少 8 位");
        }
        String lower = p.toLowerCase();
        String u = username == null ? "" : username.trim().toLowerCase();
        if (!u.isBlank() && (lower.equals(u) || lower.contains(u))) {
            throw ApiException.badRequest("密码过于简单：不能与用户名相同或包含用户名");
        }
        Set<String> blacklist =
                Set.of(
                        "12345678",
                        "123456789",
                        "password",
                        "qwerty123",
                        "admin123",
                        "11111111",
                        "00000000");
        if (blacklist.contains(lower)) {
            throw ApiException.badRequest("密码过于简单：请更换更复杂的密码");
        }

        boolean hasLower = p.chars().anyMatch(Character::isLowerCase);
        boolean hasUpper = p.chars().anyMatch(Character::isUpperCase);
        boolean hasDigit = p.chars().anyMatch(Character::isDigit);
        boolean hasSpecial = p.chars().anyMatch(ch -> !Character.isLetterOrDigit(ch));
        int classes = (hasLower ? 1 : 0) + (hasUpper ? 1 : 0) + (hasDigit ? 1 : 0) + (hasSpecial ? 1 : 0);
        if (classes < 3) {
            throw ApiException.badRequest("密码过于简单：需包含大写/小写/数字/符号中的至少 3 类");
        }
    }

    @Transactional(readOnly = true)
    public AuthResponse login(LoginRequest req) {
        AppUser u = userRepository
                .findByUsername(req.getUsername().trim())
                .orElseThrow(() -> ApiException.unauthorized("用户名或密码错误"));
        if (!passwordEncoder.matches(req.getPassword(), u.getPassword())) {
            throw ApiException.unauthorized("用户名或密码错误");
        }
        if (!u.isEnabled()) {
            throw ApiException.forbidden("账号已禁用");
        }
        String token = jwtService.generateToken(u);
        return new AuthResponse(token, u.getId(), u.getUsername(), u.getRole());
    }
}
