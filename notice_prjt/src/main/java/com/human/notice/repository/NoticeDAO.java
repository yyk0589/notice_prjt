package com.human.notice.repository;

import java.util.List;

import com.human.notice.vo.NoticeVO;
import org.apache.ibatis.annotations.Mapper;
import org.springframework.dao.DataAccessException;

@Mapper
public interface NoticeDAO {


    List<NoticeVO> selectAllNotices() throws DataAccessException;

}
