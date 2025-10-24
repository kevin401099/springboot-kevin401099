<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%-- <%@ taglib uri="/WEB-INF/tld/taglib.tld" prefix="tag"%> --%>
<%@ taglib uri="http://www.springframework.org/tags/form" prefix="form" %>
<%@ taglib prefix="tag" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<%@ include file="/WEB-INF/include/_headermenu.jsp" %>
<form:form modelAttribute="formData" action="/ums/user" method="post">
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
			<div class="col-md-2"><label class="label-form">Login :</label></div>
			<div class="col-md-4"><form:input path="login" id="login"/></div>
			<div class="col-md-2"><label class="label-form">Password :</label></div>
			<div class="col-md-2"><form:input path="password" id="password"/></div>
		</div>
		<div class="row" style="display:none;">
			<div class="col-md-2"><label class="label-form">Id :</label></div>
			<div class="col-md-4"><form:input path="id" id="id"/></div>
		</div>
		<input class="btn btn-success" type="Submit" value=" บันทึก " />
		<a class="btn btn-danger" href="/ums/user" type="button" ><i class="fas fa-times-circle"></i> ยกเลิก</a>
	</div>
</div>
</form:form>
<%@ include file="/WEB-INF/include/_footermenu.jsp" %>