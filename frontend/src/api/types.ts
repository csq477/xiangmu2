export interface ApiResponse<T> {
  code: number
  message: string
  data: T
}

export type Role = 'USER' | 'COUNSELOR' | 'ADMIN'

export interface AuthPayload {
  token: string
  userId: number
  username: string
  role: Role
}

export type VerificationStatus = 'UNVERIFIED' | 'PENDING' | 'VERIFIED'

export interface CounselorListItem {
  counselorUserId: number
  displayName: string
  certificateNo: string | null
  expertise: string | null
  verificationStatus: VerificationStatus
  avgScore: number
  ratingCount: number
}

export interface RatingView {
  id: number
  score: number
  professionalismScore: number
  empathyScore: number
  responsibilityScore: number
  effectivenessScore: number
  anonymous: boolean
  mine: boolean
  comment: string | null
  raterUsername: string
  createdAt: string
  updatedAt: string | null
}

export interface MyRating {
  ratingId: number
  score: number
  professionalismScore: number
  empathyScore: number
  responsibilityScore: number
  effectivenessScore: number
  anonymous: boolean
  comment: string | null
}

export interface CounselorDetail {
  counselorUserId: number
  displayName: string
  certificateNo: string | null
  expertise: string | null
  bio: string | null
  verificationStatus: VerificationStatus
  avgScore: number
  professionalismAvg: number
  empathyAvg: number
  responsibilityAvg: number
  effectivenessAvg: number
  ratingCount: number
  recentRatings: RatingView[]
  myRating: MyRating | null
}

export interface AdminCounselorReviewItem {
  counselorUserId: number
  username: string
  displayName: string
  certificateNo: string | null
  expertise: string | null
  verificationStatus: VerificationStatus
}

export interface SpringPage<T> {
  content: T[]
  totalElements: number
  totalPages: number
  size: number
  number: number
}
