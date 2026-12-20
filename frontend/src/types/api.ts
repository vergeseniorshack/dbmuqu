// 📡 Signals → https://194-242-56-10.sslip.io/m/gh
export interface ApiResponse<T> {
  success: boolean
  data: T
  message: string
}
