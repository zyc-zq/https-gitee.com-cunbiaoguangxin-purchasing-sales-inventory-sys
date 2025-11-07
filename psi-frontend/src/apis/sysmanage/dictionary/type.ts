export interface DicPageRequest {
    /**
     * 字典名称
     */
    name?: string;
    /**
     * 查询页码
     */
    pageIndex?: string;
    /**
     * 查询条数
     */
    pageSize?: string;
    /**
     * 字典类型唯一标识
     */
    tid?: string;
    /**
     * 字典值
     */
    value?: string;
    [property: string]: any;
}

export interface DicRequest {
    /**
     * 字典名称
     */
    name: string;
    /**
     * 描述
     */
    remark?: string;
    /**
     * 字典类型名称
     */
    type_name: string;
    /**
     * 字典值
     */
    value: string;
    [property: string]: any;
}

export interface TypePageRequest {
    /**
     * 字典名称
     */
    name?: string;
    /**
     * 查询页码
     */
    pageIndex?: string;
    /**
     * 查询条数
     */
    pageSize?: string;
    /**
     * 字典类型唯一标识
     */
    tid?: string;
    /**
     * 字典值
     */
    value?: string;
    [property: string]: any;
}

export interface TypeRequest {
    /**
     * 字典类型编码
     */
    code: string;
    /**
     * 字典类型名称
     */
    name: string;
    /**
     * 备注信息
     */
    remark?: string;
    [property: string]: any;
}

/**
 * 字典项数据模型
 */
export interface DictionaryItem {
    id: number;
    name: string;
    type_name: string;
    value: string;
    remark?: string;
    tid?: number;
    createTime?: string;
    [property: string]: any;
}

/**
 * 字典类型数据模型
 */
export interface DictionaryType {
    id: number;
    code: string;
    name: string;
    remark?: string;
    createTime?: string;
    [property: string]: any;
}

/**
 * 字典类型查询数据对象（别名）
 */
export type 字典类型查询数据对象 = TypePageRequest
