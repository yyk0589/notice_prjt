package com.human.notice.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.human.notice.service.NoticeService;
import com.human.notice.vo.NoticeVO;

@Controller
@RequestMapping("/notice")
public class NoticeController {

    @Autowired
    NoticeService noticeService;

    @GetMapping("/notice_list.do")
    public String listNotice(Model model) throws Exception {

        List<NoticeVO> noticeVOList = noticeService.listNotices();
        model.addAttribute("noticeVOList", noticeVOList);
        return "notice/notice_list";
    }
}
