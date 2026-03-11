package com.homework.backend.mapper;

import com.homework.backend.entity.Notice;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 公告数据访问层
 * 处理公告相关的数据库操作
 */
@Mapper
public interface NoticeMapper {
    
    /**
     * 根据ID查询公告
     * @param id 公告ID
     * @return 公告对象
     */
    Notice selectById(@Param("id") Long id);
    
    /**
     * 分页查询公告列表
     * @param keyword 关键词
     * @param status 状态
     * @param offset 偏移量
     * @param pageSize 每页数量
     * @return 公告列表
     */
    List<Notice> selectList(@Param("keyword") String keyword, @Param("status") Integer status,
                            @Param("offset") Integer offset, @Param("pageSize") Integer pageSize);
    
    /**
     * 统计公告总数
     * @param keyword 关键词
     * @param status 状态
     * @return 总数
     */
    Long countList(@Param("keyword") String keyword, @Param("status") Integer status);
    
    /**
     * 查询最新公告
     * @param limit 数量限制
     * @return 公告列表
     */
    List<Notice> selectLatest(@Param("limit") Integer limit);
    
    /**
     * 插入公告
     * @param notice 公告对象
     * @return 影响行数
     */
    int insert(Notice notice);
    
    /**
     * 更新公告
     * @param notice 公告对象
     * @return 影响行数
     */
    int update(Notice notice);
    
    /**
     * 删除公告
     * @param id 公告ID
     * @return 影响行数
     */
    int delete(@Param("id") Long id);
}
