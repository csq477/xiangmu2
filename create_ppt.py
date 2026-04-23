# -*- coding: utf-8 -*-
from pptx import Presentation
from pptx.util import Inches, Pt
from pptx.dml.color import RgbColor
from pptx.enum.text import PP_ALIGN, MSO_ANCHOR
from pptx.enum.shapes import MSO_SHAPE

prs = Presentation()
prs.slide_width = Inches(13.333)
prs.slide_height = Inches(7.5)

def add_title_slide(prs, title, subtitle=""):
    slide_layout = prs.slide_layouts[6]
    slide = prs.slides.add_slide(slide_layout)

    shape = slide.shapes.add_shape(MSO_SHAPE.RECTANGLE, 0, Inches(2.5), Inches(13.333), Inches(2.5))
    shape.fill.solid()
    shape.fill.fore_color.rgb = RgbColor(0x1a, 0x5c, 0x8a)
    shape.line.fill.background()

    title_box = slide.shapes.add_textbox(Inches(0.5), Inches(2.8), Inches(12.333), Inches(1))
    tf = title_box.text_frame
    p = tf.paragraphs[0]
    p.text = title
    p.font.size = Pt(44)
    p.font.bold = True
    p.font.color.rgb = RgbColor(255, 255, 255)
    p.alignment = PP_ALIGN.CENTER

    if subtitle:
        sub_box = slide.shapes.add_textbox(Inches(0.5), Inches(4), Inches(12.333), Inches(0.6))
        tf = sub_box.text_frame
        p = tf.paragraphs[0]
        p.text = subtitle
        p.font.size = Pt(24)
        p.font.color.rgb = RgbColor(200, 200, 200)
        p.alignment = PP_ALIGN.CENTER

    return slide

def add_content_slide(prs, title, contents):
    slide_layout = prs.slide_layouts[6]
    slide = prs.slides.add_slide(slide_layout)

    header = slide.shapes.add_shape(MSO_SHAPE.RECTANGLE, 0, 0, Inches(13.333), Inches(1.2))
    header.fill.solid()
    header.fill.fore_color.rgb = RgbColor(0x1a, 0x5c, 0x8a)
    header.line.fill.background()

    title_box = slide.shapes.add_textbox(Inches(0.5), Inches(0.25), Inches(12.333), Inches(0.8))
    tf = title_box.text_frame
    p = tf.paragraphs[0]
    p.text = title
    p.font.size = Pt(32)
    p.font.bold = True
    p.font.color.rgb = RgbColor(255, 255, 255)

    content_box = slide.shapes.add_textbox(Inches(0.5), Inches(1.5), Inches(12.333), Inches(5.5))
    tf = content_box.text_frame
    tf.word_wrap = True

    for i, content in enumerate(contents):
        if i == 0:
            p = tf.paragraphs[0]
        else:
            p = tf.add_paragraph()
        p.text = content
        p.font.size = Pt(22)
        p.font.color.rgb = RgbColor(51, 51, 51)
        p.space_after = Pt(14)
        p.level = 0

    return slide

def add_two_column_slide(prs, title, left_contents, right_contents, left_title="", right_title=""):
    slide_layout = prs.slide_layouts[6]
    slide = prs.slides.add_slide(slide_layout)

    header = slide.shapes.add_shape(MSO_SHAPE.RECTANGLE, 0, 0, Inches(13.333), Inches(1.2))
    header.fill.solid()
    header.fill.fore_color.rgb = RgbColor(0x1a, 0x5c, 0x8a)
    header.line.fill.background()

    title_box = slide.shapes.add_textbox(Inches(0.5), Inches(0.25), Inches(12.333), Inches(0.8))
    tf = title_box.text_frame
    p = tf.paragraphs[0]
    p.text = title
    p.font.size = Pt(32)
    p.font.bold = True
    p.font.color.rgb = RgbColor(255, 255, 255)

    if left_title:
        lt_box = slide.shapes.add_textbox(Inches(0.5), Inches(1.4), Inches(5.8), Inches(0.5))
        tf = lt_box.text_frame
        p = tf.paragraphs[0]
        p.text = left_title
        p.font.size = Pt(22)
        p.font.bold = True
        p.font.color.rgb = RgbColor(0x1a, 0x5c, 0x8a)

    left_box = slide.shapes.add_textbox(Inches(0.5), Inches(1.9 if left_title else 1.5), Inches(5.8), Inches(5))
    tf = left_box.text_frame
    tf.word_wrap = True
    for i, content in enumerate(left_contents):
        if i == 0:
            p = tf.paragraphs[0]
        else:
            p = tf.add_paragraph()
        p.text = content
        p.font.size = Pt(18)
        p.font.color.rgb = RgbColor(51, 51, 51)
        p.space_after = Pt(10)

    if right_title:
        rt_box = slide.shapes.add_textbox(Inches(6.8), Inches(1.4), Inches(5.8), Inches(0.5))
        tf = rt_box.text_frame
        p = tf.paragraphs[0]
        p.text = right_title
        p.font.size = Pt(22)
        p.font.bold = True
        p.font.color.rgb = RgbColor(0x1a, 0x5c, 0x8a)

    right_box = slide.shapes.add_textbox(Inches(6.8), Inches(1.9 if right_title else 1.5), Inches(5.8), Inches(5))
    tf = right_box.text_frame
    tf.word_wrap = True
    for i, content in enumerate(right_contents):
        if i == 0:
            p = tf.paragraphs[0]
        else:
            p = tf.add_paragraph()
        p.text = content
        p.font.size = Pt(18)
        p.font.color.rgb = RgbColor(51, 51, 51)
        p.space_after = Pt(10)

    return slide

def add_diagram_slide(prs, title, items):
    slide_layout = prs.slide_layouts[6]
    slide = prs.slides.add_slide(slide_layout)

    header = slide.shapes.add_shape(MSO_SHAPE.RECTANGLE, 0, 0, Inches(13.333), Inches(1.2))
    header.fill.solid()
    header.fill.fore_color.rgb = RgbColor(0x1a, 0x5c, 0x8a)
    header.line.fill.background()

    title_box = slide.shapes.add_textbox(Inches(0.5), Inches(0.25), Inches(12.333), Inches(0.8))
    tf = title_box.text_frame
    p = tf.paragraphs[0]
    p.text = title
    p.font.size = Pt(32)
    p.font.bold = True
    p.font.color.rgb = RgbColor(255, 255, 255)

    colors = [RgbColor(0x1a, 0x5c, 0x8a), RgbColor(0x27, 0x7d, 0xaa), RgbColor(0x34, 0x9e, 0xca), RgbColor(0x45, 0xb5, 0xe0), RgbColor(0x5c, 0xc8, 0xf0)]

    box_width = 2.3
    box_height = 1.8
    start_x = 0.7
    y = 2.5
    gap = 0.35

    for i, (item_title, item_desc) in enumerate(items):
        x = start_x + i * (box_width + gap)

        box = slide.shapes.add_shape(MSO_SHAPE.ROUNDED_RECTANGLE, Inches(x), Inches(y), Inches(box_width), Inches(box_height))
        box.fill.solid()
        box.fill.fore_color.rgb = colors[i % len(colors)]
        box.line.fill.background()

        title_tf = box.text_frame
        title_tf.word_wrap = True
        p = title_tf.paragraphs[0]
        p.text = item_title
        p.font.size = Pt(16)
        p.font.bold = True
        p.font.color.rgb = RgbColor(255, 255, 255)
        p.alignment = PP_ALIGN.CENTER

        if item_desc:
            desc_tf = box.text_frame
            desc_tf.word_wrap = True
            p2 = desc_tf.add_paragraph()
            p2.text = item_desc
            p2.font.size = Pt(12)
            p2.font.color.rgb = RgbColor(220, 220, 220)
            p2.alignment = PP_ALIGN.CENTER

    return slide

add_title_slide(prs,
    '基于SpringBoot和Vue3的心理咨询师\n资质查询与评价系统',
    '设计与实现\n答辩人：XXX | 指导老师：XXX')

add_content_slide(prs, '目录', [
    '一、项目背景与意义',
    '二、需求分析',
    '三、系统功能架构',
    '四、技术选型与介绍',
    '五、系统设计',
    '六、数据库设计',
    '七、核心功能展示',
    '八、前端界面展示',
    '九、后端架构展示',
    '十、安全机制',
    '十一、项目特色与创新',
    '十二、开发过程',
    '十三、总结与展望'
])

add_content_slide(prs, '一、项目背景与意义', [
    '【社会背景】',
    '  心理健康问题日益受到关注，心理咨询需求快速增长',
    '  心理咨询市场乱象丛生，伪心理咨询现象严重',
    '  公众难以辨别心理咨询师真实资质',
    '',
    '【项目意义】',
    '  提供权威的心理咨询师资质查询平台',
    '  帮助用户验证咨询师证书编号的真实性',
    '  通过用户评价机制，实现信息公开透明',
    '  有效避免伪心理咨询，保护消费者权益'
])

add_content_slide(prs, '二、需求分析', [
    '【用户角色】',
    '  普通用户：查询咨询师资质、查看评价、预约咨询',
    '  心理咨询师：管理个人资料、查看评价统计',
    '  管理员：审核咨询师资质、管理用户权限',
    '',
    '【核心功能需求】',
    '  咨询师证书编号查询与验证',
    '  擅长领域分类检索',
    '  用户评分与评价系统',
    '  咨询师资料管理与展示',
    '  管理员审核机制'
])

add_diagram_slide(prs, '三、系统功能架构', [
    ('用户管理', '注册登录\n权限控制'),
    ('资质查询', '证书编号查询\n条件筛选'),
    ('评价系统', '评分机制\n评论展示'),
    ('咨询师管理', '资料维护\n状态审核'),
    ('后台管理', '审核机制\n数据统计')
])

add_two_column_slide(prs, '四、技术选型与介绍',
    [
        '【前端技术栈】',
        '  Vue3 + TypeScript',
        '    - 组合式API (Composition API)',
        '    - TypeScript类型安全',
        '  Vite 构建工具',
        '    - 快速热更新',
        '    - 现代化开发体验',
        '  Vue Router 路由管理',
        '  Pinia 状态管理',
        '  Axios HTTP客户端'
    ],
    [
        '【后端技术栈】',
        '  Spring Boot 2.7',
        '    - 快速构建微服务',
        '    - 自动配置',
        '  Spring Security',
        '    - JWT身份认证',
        '    - 权限控制',
        '  Spring Data JPA',
        '    - 持久化数据访问',
        '  MySQL 数据库',
        '  Maven 项目管理'
    ],
    '前端技术', '后端技术'
)

add_content_slide(prs, '五、系统设计', [
    '【系统架构】',
    '  采用前后端分离架构',
    '  RESTful API风格设计',
    '  JWT Token无状态认证',
    '',
    '【模块划分】',
    '  认证模块 (Auth)：用户注册、登录、Token管理',
    '  咨询师模块 (Counselor)：资料查询、详情展示',
    '  评价模块 (Rating)：评分、评论、统计',
    '  管理模块 (Admin)：资质审核、用户管理'
])

add_content_slide(prs, '六、数据库设计', [
    '【核心数据表】',
    '',
    '  AppUser - 用户信息表',
    '    存储用户账号、密码加密存储、角色信息',
    '',
    '  CounselorProfile - 咨询师资料表',
    '    证书编号、擅长领域、资质状态、个人简介',
    '',
    '  Rating - 评价记录表',
    '    评分分值、评价内容、评价时间、关联用户与咨询师',
    '',
    '  Role - 角色表',
    '    定义USER、COUNSELOR、ADMIN三种角色'
])

add_content_slide(prs, '七、核心功能展示', [
    '【资质查询功能】',
    '  支持按证书编号精确查询',
    '  支持按擅长领域分类筛选',
    '  支持多条件组合查询',
    '  查询结果展示咨询师详细信息',
    '',
    '【评价系统功能】',
    '  五星评分机制',
    '  用户评价内容展示',
    '  平均评分实时计算',
    '  评价统计图表展示'
])

add_content_slide(prs, '八、前端界面展示', [
    '【页面设计】',
    '  首页：搜索框、推荐咨询师展示',
    '  咨询师列表页：卡片式展示、筛选排序',
    '  咨询师详情页：资质信息、用户评价',
    '  个人中心：资料编辑、评价管理',
    '  管理员后台：审核列表、数据统计',
    '',
    '【技术特点】',
    '  响应式布局设计',
    '  友好的用户交互体验',
    '  清晰的视觉层次'
])

add_content_slide(prs, '九、后端架构展示', [
    '【Controller层】',
    '  AuthController - 认证接口',
    '  CounselorPublicController - 公开查询接口',
    '  CounselorMeController - 咨询师个人接口',
    '  RatingController - 评价接口',
    '  AdminCounselorReviewController - 管理员审核接口',
    '',
    '【Service层】',
    '  业务逻辑处理、数据校验、事务管理'
])

add_content_slide(prs, '十、安全机制', [
    '【身份认证】',
    '  JWT (JSON Web Token) 无状态认证',
    '  Token过期时间自动刷新',
    '  登录失败次数限制',
    '',
    '【权限控制】',
    '  基于角色的访问控制 (RBAC)',
    '  Spring Security细粒度权限管理',
    '  接口级别权限注解',
    '',
    '【数据安全】',
    '  密码BCrypt加密存储',
    '  SQL注入防护',
    '  CORS跨域配置'
])

add_content_slide(prs, '十一、项目特色与创新', [
    '【特色亮点】',
    '  资质可验证：对接证书编号数据库，支持实时核验',
    '  评价透明化：公开的用户评分系统，信息透明可查',
    '  领域精细化：咨询师擅长领域分类，便于精准匹配',
    '',
    '【创新点】',
    '  首次将心理咨询师资质查询与用户评价相结合',
    '  设计了一套完整的咨询师准入审核机制',
    '  实现了防伪功能，有效遏制伪心理咨询'
])

add_content_slide(prs, '十二、开发过程', [
    '【项目周期】',
    '  需求调研与可行性分析',
    '  系统设计与数据库建模',
    '  后端接口开发与测试',
    '  前端页面开发与联调',
    '  系统集成测试与优化',
    '  项目部署与上线',
    '',
    '【团队协作】',
    '  使用Git进行版本控制',
    '  前后端分离并行开发',
    '  定期代码评审与集成测试'
])

add_title_slide(prs,
    '感谢聆听',
    '恳请各位老师批评指正')

output_path = r'd:\shixun\xiangmu2\心理咨询师资质查询与评价系统_答辩PPT.pptx'
prs.save(output_path)
print('PPT已生成：' + output_path)