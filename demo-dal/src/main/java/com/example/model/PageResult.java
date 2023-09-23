package com.example.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.github.pagehelper.PageInfo;
import com.google.gson.annotations.SerializedName;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Builder(toBuilder = true)
@AllArgsConstructor
@NoArgsConstructor
public class PageResult<T> {
    /**
     * 当前页号
     */
    @JsonProperty("current_page")
    @SerializedName("current_page")
    private Integer currentPage;
    /**
     * 单页大小
     */
    @JsonProperty("page_size")
    @SerializedName("page_size")
    private Integer pageSize;
    /**
     * 总页数
     */
    @JsonProperty("total_page")
    @SerializedName("total_page")
    private Integer totalPage;
    /**
     * 总数
     */
    @JsonProperty("total")
    @SerializedName("total")
    private Long total;

    /**
     * 结果列表
     */
    @JsonProperty("list")
    @SerializedName("list")
    private List<T> list;

    public static <T> PageResult<T> fromPage(PageInfo<T> page) {
        PageResult<T> pageResult = new PageResult<>();
        pageResult = pageResult.toBuilder()
                .currentPage(page.getPageNum())
                .totalPage(page.getPages())
                .pageSize(page.getPageSize())
                .total(page.getTotal())
                .list(page.getList())
                .build();
        return pageResult;
    }
}