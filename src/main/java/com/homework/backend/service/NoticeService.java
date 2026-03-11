package com.homework.backend.service;

import com.homework.backend.dto.PageDTO;
import com.homework.backend.dto.Result;
import com.homework.backend.entity.Notice;

import java.util.List;
import java.util.Map;

/**
 * 公告服务接口
 */
public interface NoticeService {
    
    Result<Notice> getById(Long id);
    
    Result<List<Notice>> getList(PageDTO pageDTO);
    
    Result<List<Notice>> getLatest(Integer limit);
    
    Result<Void> add(Notice notice);
    
    Result<Void> update(Notice notice);
    
    Result<Void> delete(Long id);
}
