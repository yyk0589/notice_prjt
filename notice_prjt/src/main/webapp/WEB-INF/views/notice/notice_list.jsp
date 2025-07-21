<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" isELIgnored="false" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<c:set var="contextPath" value="${pageContext.request.contextPath}" />
<%
    request.setCharacterEncoding("UTF-8");
%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>공지사항</title>
    <style>
        body {
            font-family: '맑은 고딕', sans-serif;
            margin: 30px;
        }
        h2 {
            text-align: center;
            font-size: 28px;
            margin-bottom: 30px;
        }
        table {
            width: 80%;
            margin: 0 auto;
            border-collapse: collapse;
            font-size: 16px;
        }
        th, td {
            border: 1px solid #999;
            padding: 10px;
            text-align: center;
        }
        th {
            background-color: #f2f2f2;
        }
        td.title {
            text-align: left;
        }
        a.title-link {
            text-decoration: none;
            color: #333;
        }
        a.title-link:hover {
            text-decoration: underline;
        }
        .no-data {
            text-align: center;
            font-size: 16px;
            padding: 20px;
        }
    </style>
</head>
<body>

<h2>공지사항</h2>

<table>
    <tr>
        <th style="width:10%;">번호</th>
        <th style="width:15%;">구분</th>
        <th style="width:50%;">제목</th>
        <th style="width:25%;">작성일</th>
    </tr>

    <c:choose>

        <c:when test="${empty noticeVOList}">
            <tr>
                <td colspan="4" class="no-data">등록된 공지사항이 없습니다.</td>
            </tr>
        </c:when>

        <c:otherwise>

            <c:forEach var="notice" items="${noticeVOList}" varStatus="status">

                <tr>
                    <td>${notice.nIdx}</td>
                    <td>${notice.nCategory}</td>
                    <td class="title">
                        <a class="title-link" href="${contextPath}/notice/view.do?nIdx=${notice.nIdx}">
                                ${notice.nTitle}
                        </a>
                    </td>
                    <td>
                        <fmt:formatDate value="${notice.nRegdate}" pattern="yyyy-MM-dd" />
                    </td>
                </tr>
            </c:forEach>

        </c:otherwise>

    </c:choose>

</table>

</body>
</html>
