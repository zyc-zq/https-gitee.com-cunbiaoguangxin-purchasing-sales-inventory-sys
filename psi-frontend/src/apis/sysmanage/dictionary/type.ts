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
