package com.human.notice.service;

import java.util.List;
import com.human.notice.vo.NoticeVO;
import org.springframework.dao.DataAccessException;

public interface NoticeService {
    List<NoticeVO> listNotices() throws Exception;
}
