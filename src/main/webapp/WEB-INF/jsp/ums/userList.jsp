<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%-- <%@ taglib uri="/WEB-INF/tld/taglib.tld" prefix="tag"%> --%>
<%@ taglib uri="http://www.springframework.org/tags/form" prefix="form" %>
<%@ taglib prefix="tag" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<%@ include file="/WEB-INF/include/_headermenu.jsp" %>
<form action="/ums/user" method="get">
<input type="hidden" name="data_index" value="" />
<div class="container-fluid py-5">
	<div class="container py-5">
		<h1 class="mb-4">ผู้ใช้งาน</h1>
		<div class="row">
			<div class="col-md-12">
				<div class="box">
					<div class="box-header with-border"><h3 class="box-title"></h3> </div>
				</div>
			</div>
		</div>
		<div class="row">
			<div class="table-responsive">
			    <table class="table">
			        <thead>
			            <tr>
			                <th>id</th>
			                <th>Login</th>
			                <th>Password</th>
			                <th>&nbsp;</th>
			            </tr>
			        </thead>
			        <tbody>
			        	<tag:forEach var="user" items="${list}" varStatus="status">
			        		<tr>
			        			<td>${status.index + 1}</td>
			        			<td>${user.login}</td>
			        			<td>${user.password}</td>
			        			<td>
			        				<a class="btn btn-success btn-xs" href="javascript:doCmd('/ums/user/view', ${user.id})" title="copy ข้อมูล" ><i class="fa fa-copy" aria-hidden="true"></i></a>
			        			</td>
			        		</tr>
			        	</tag:forEach>
<!-- 			            <tr th:each = {p : ${list}}> -->
<%-- 			                <th th:text="${p.id}">1</th> --%>
<%-- 			                <td th:text="${p.login}">Mark</td> --%>
<!-- 			                <td>Otto</td> -->
<!-- 			            </tr> -->
			        </tbody>
			    </table>
			</div>
		</div>
		<button class="btn btn-success btn-md" type="button" onclick="doCmd('/ums/user/view', null);"><i class="i-w far fa-plus"></i> เพิ่มข้อมูล</button>
	</div>
</div>
</form>
<%@ include file="/WEB-INF/include/_footermenu.jsp" %>