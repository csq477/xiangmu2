import http from './http'
import type { AdminCounselorReviewItem, ApiResponse, CounselorDetail, CounselorListItem, SpringPage } from './types'

export interface CounselorSearchParams {
  certificateNo?: string
  expertise?: string
  minRating?: number
  page?: number
  size?: number
}

export async function fetchCounselors(params: CounselorSearchParams) {
  const { data } = await http.get<ApiResponse<SpringPage<CounselorListItem>>>('/counselors', { params })
  return data.data!
}

export async function fetchCounselorDetail(id: number) {
  const { data } = await http.get<ApiResponse<CounselorDetail>>(`/counselors/${id}`)
  return data.data!
}

export interface RatingPayload {
  professionalismScore: number
  empathyScore: number
  responsibilityScore: number
  effectivenessScore: number
  anonymous: boolean
  comment: string
}

export async function createRating(counselorUserId: number, payload: RatingPayload) {
  await http.post(`/counselors/${counselorUserId}/ratings`, { ...payload, comment: payload.comment || null })
}

export async function updateRating(ratingId: number, payload: RatingPayload) {
  await http.put(`/ratings/${ratingId}`, { ...payload, comment: payload.comment || null })
}

export interface ProfileUpdate {
  displayName: string
  certificateNo?: string | null
  expertise?: string | null
  bio?: string | null
}

export async function fetchMyProfile() {
  const { data } = await http.get<ApiResponse<CounselorDetail>>('/counselor/me/profile')
  return data.data!
}

export async function updateMyProfile(body: ProfileUpdate) {
  const { data } = await http.put<ApiResponse<CounselorDetail>>('/counselor/me/profile', body)
  return data.data!
}

export async function fetchPendingCounselors() {
  const { data } = await http.get<ApiResponse<AdminCounselorReviewItem[]>>('/admin/counselors/pending')
  return data.data!
}

export async function verifyCounselor(counselorUserId: number) {
  await http.put(`/admin/counselors/${counselorUserId}/verify`)
}

export async function rejectCounselor(counselorUserId: number) {
  await http.put(`/admin/counselors/${counselorUserId}/reject`)
}
