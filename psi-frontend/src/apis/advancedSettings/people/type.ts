export interface ApiResponse<T = any> {
  code: number
  message: string
  data?: T
  total?: number
}

export interface OrgNode {
  id: string
  name: string
  parentId?: string | null
  children?: OrgNode[]
}

export interface PeopleDTO {
  id?: string
  name: string
  number: string
  orgId: string | null
  sex?: number
  tel?: string
  address?: string
  idCard?: string
  remark?: string
  more?: Record<string, any>
}

export interface PeopleListQuery {
  name?: string
  number?: string
  sex?: number | ''
  tel?: string
  address?: string
  idCard?: string
  remark?: string
  page?: number
  size?: number
}


