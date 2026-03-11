package com.homework.backend.service.impl;

import com.homework.backend.dto.PageDTO;
import com.homework.backend.dto.Result;
import com.homework.backend.entity.Notice;
import com.homework.backend.exception.BusinessException;
import com.homework.backend.mapper.NoticeMapper;
import com.homework.backend.service.NoticeService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 公告服务实现类
 */
@Service
public class NoticeServiceImpl implements NoticeService {
    
    private static final Logger log = LoggerFactory.getLogger(NoticeServiceImpl.class);
    
    @Autowired
    private NoticeMapper noticeMapper;
    
    @Override
    public Result<Notice> getById(Long id) {
        Notice notice = noticeMapper.selectById(id);
        if (notice == null) {
            throw new BusinessException("公告不存在");
        }
        return Result.success(notice);
    }
    
    @Override
    public Result<List<Notice>> getList(PageDTO pageDTO) {
        int offset = (pageDTO.getPageNum() - 1) * pageDTO.getPageSize();
        List<Notice> notices = noticeMapper.selectList(pageDTO.getKeyword(), pageDTO.getStatus(), 
                offset, pageDTO.getPageSize());
        Long total = noticeMapper.countList(pageDTO.getKeyword(), pageDTO.getStatus());
        return Result.success(notices, total);
    }
    
    @Override
    public Result<List<Notice>> getLatest(Integer limit) {
        List<Notice> notices = noticeMapper.selectLatest(limit);
        return Result.success(notices);
    }
    
    @Override
    public Result<Void> add(Notice notice) {
        log.info("添加公告: {}", notice.getTitle());
        notice.setStatus(1);
        noticeMapper.insert(notice);
        log.info("添加公告成功: {}", notice.getTitle());
        return Result.success();
    }
    
    @Override
    public Result<Void> update(Notice notice) {
        log.info("更新公告: {}", notice.getId());
        Notice existNotice = noticeMapper.selectById(notice.getId());
        if (existNotice == null) {
            throw new BusinessException("公告不存在");
        }
        noticeMapper.update(notice);
        log.info("更新公告成功: {}", notice.getId());
        return Result.success();
    }
    
    @Override
    public Result<Void> delete(Long id) {
        log.info("删除公告: {}", id);
        noticeMapper.delete(id);
        log.info("删除公告成功: {}", id);
        return Result.success();
    }
}
