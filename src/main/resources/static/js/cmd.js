function getForm() {
	return document.forms[0];
}
function doCmd(cmd, index) {
	var form = getForm();
	if(index != null) form.elements['data_index'].value = index;
	form.action = cmd;
	form.submit();
}