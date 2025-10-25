export interface PageRequest {
    /**
     * 查询页码
     */
    pageIndex?: number;
    /**
     * 查询条数
     */
    pageSize?: number;
    /**
     * 文件存储方式（字典值）
     */
    saveType?: string;
    /**
     * 状态：0=未使用，1=使用中
     */
    status?: number;
    /**
     * 模板编码
     */
    templateCode?: string;
    /**
     * 模板名称关键词，模糊匹配
     */
    templateName?: string;
    [property: string]: any;
}

/**
 * 导入模板列表
 */
export interface ImportTemplateList {
    /**
     * 模板ID
     */
    id?: number;
    /**
     * 备注
     */
    remark?: string;
    /**
     * 文件存储方式
     */
    saveType?: string;
    /**
     * 状态：0=未使用，1=使用中
     */
    status?: number;
    /**
     * 模板编码
     */
    templateCode?: string;
    /**
     * 模板名称
     */
    templateName?: string;
    [property: string]: any;
}
