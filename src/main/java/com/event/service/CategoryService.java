package com.event.service;

import com.event.pojo.Category;
import com.event.pojo.Result;

import java.util.List;

public interface CategoryService {
    /**
     * 新增分类
     * @param category
     */
    void add(Category category);

    /**
     * 列表查询
     * @return
     */
    List<Category> list();

    /**
     * 根据id查询分类信息
     * @param id
     * @return
     */
    Category findById(Integer id);

    /**
     * 更新分类
     * @param category
     */
    void update(Category category);

    /**
     * 删除文章分类
     *
     * @param id
     * @return
     */
    Category delete(Integer id);
}
