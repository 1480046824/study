/* 窗口变化 */
window.onresize = function() {
	layout();
}
/* 页面加载 */
window.onload = function() {
	selectProjectList();
	layout();
}

/* 请求网址前缀 */
var http = "http://192.168.1.2:8888/";
var xmlhttp = "";

function StringArrayHashMap(str) {

	var array = [];
	var arrays = str.substring(2, str.length - 2).split("},{");
	for (var i = 0; i < arrays.length; i++) {
		var maps = arrays[i];
		maps = maps.split(",");
		var map = {};
		for (var j = 0; j < maps.length; j++) {
			var val = maps[j].split("=");
			map[val[0]] = val[1];
		}
		array.push(map);
	}
	return sArray;

/* http://127.0.0.1:8080/projectState=edit&page=1&row=10 */
}

/* 查询项目列表 */
function selectProjectList() {
	var url = "findProjectList";
	var param = "projectState=edit&page=1&row=10";

	if (window.XMLHttpRequest) {
		xmlhttp = new XMLHttpRequest();
	} else {
		xmlhttp = new ActiveXObject("Microsoft.XMLHTTP");
	}
	xmlhttp.open("POST", http + url, true);
	xmlhttp.setRequestHeader("Content-type", "application/x-www-form-urlencoded; charset=utf-8");
	xmlhttp.send(param);
	xmlhttp.onreadystatechange = function() {
		if (xmlhttp.readyState == 4 && xmlhttp.status == 200) {
			var str = xmlhttp.responseText.replaceAll(" ", "");

			var text = "";
			if (str.length > 4) {


				var arrays = str.substring(2, str.length - 2).split("},{");

				for (var i = 0; i < arrays.length; i++) {
					var maps = arrays[i];

					maps = maps.split(",");

					var projectId = "";
					var projectName = "";
					for (var j = 0; j < maps.length; j++) {
						var val = maps[j].split("=");
						if (val[0] == "projectId") {

							projectId = val[1];
							console.log(projectId);
						} else if (val[0] == "projectName") {
							projectName = val[1];
						}
					}
					if (projectId != "") {
						if (i == 0) {
							text = text + "<div class='listNames' data-project='" + projectId +
								"' style='height:30px; background-color:#70B0D4;border-style:groove;border-width:1px;border-top-width:2px;border-color:#ffffff'>";
						} else {
							text = text + "<div class='listNames' data-project='" + projectId +
								"' style='height:30px; background-color:#70B0D4;border-style:groove;border-width:1px;border-color:#ffffff'>";
						}

						text = text +
							"<div class='listName'  onclick='tigger(this)' style='height:30px; line-height:30px; text-align: left;padding-left:9px; ' >" +
							projectName + "</div>";
						text = text +
							"<div class=\"page\" onclick=\"pageList(this)\" style='height:30px; line-height:30px; text-align: left;padding-left:18px; '  hidden>页面</div><div class=\"interface\" onclick=\"serverList(this)\" style='height:30px; line-height:30px; text-align: left;padding-left:18px; '  hidden>服务</div><div class=\"database\" onclick=\"dataList(this)\" style='height:30px; line-height:30px; text-align: left;padding-left:18px; '  hidden>数据</div>";

						text = text + "</div>";
					}


				}
			}
			text = text +
				"<div id=\"addList\" style='height:30px;border-style:groove;border-width:1px;border-bottom-width:2px;border-color:#ffffff'>" +
				"<div onclick=\"addProjectText()\" style='height:30px; line-height:30px;  text-align:center;width :148px;background-color:#D43E2F;'>添加项目</div></div>";

			document.getElementById("list").innerHTML = text;

		}
	};
}

/* 点击添加项目文档 */
function addProjectText() {



	/* 项目名 */
	var text = "<div id ='proText' style=\"width: 600px;height: 192px; background-color:#c21212;overflow:auto;\">\r\n" +
		"			\r\n" +
		"			<div style=\"width: 598px;height: 30px;line-height:30px; border-style:groove;border-width:1px;border-color:#ffffff'\">\r\n" +
		"				<div style=\"width: 109px;height: 28px;float:left;text-align: left;padding-left:9px; \">项目名称：</div>\r\n" +
		"				<div style=\"width: 480px;height: 28px;line-height:28px;float:right;\">\r\n" +
		"				<input type=\"text\" name=\"proName\" style=\"width: 480px;height: 26px;padding: 0px;border:0px \"/></div>\r\n" +
		"			</div>\r\n" +
		"			<div style=\"width: 598px;height: 30px;border-style:groove;border-width:1px;border-color:#ffffff'\">\r\n" +
		"				<div style=\"width: 109px;height: 28px;float:left;text-align: left;padding-left:9px;line-height:30px; \">项目描述：</div>\r\n" +
		"				<div style=\"width: 480px;height: 30px;line-height:28px;float:right;\"><input type=\"text\" name=\"proDesc\" \r\n" +
		"						style=\"height:26px;width:480px ;padding: 0px; border:0px;\" /></div>\r\n" +
		"			</div>\r\n" +
		"			<div style=\"width: 598px;height: 30px;border-style:groove;border-width:1px;border-color:#ffffff'\">\r\n" +
		"				<div style=\"width: 109px;height: 28px;float:left;text-align: left;padding-left:9px;line-height:30px; \">项目文件：</div>\r\n" +
		"				<div style=\"width: 480px;height: 30px;float:right;\"><input type=\"file\" name=\"proFile\"\r\n" +
		"						style=\"height:30px;width:480px ;padding: 0px; border:0px;\" /></div>\r\n" +
		"			</div>\r\n" +
		"			<div style=\"width: 598px;height: 30px; line-height:30px;border-style:groove;border-width:1px;border-color:#ffffff'\">\r\n" +
		"				<div style=\"width: 109px;height: 28px;float:left;text-align: left;padding-left:9px; \">项目类型：</div>\r\n" +
		"				<div style=\"width: 480px;height: 28px;float:right;\">\r\n" +
		"					<input type=\"radio\" name=\"proClass\" value=\"web\"\r\n" +
		"						checked=\"checked\" />网页&nbsp&nbsp&nbsp&nbsp&nbsp&nbsp\r\n" +
		"					<input type=\"radio\" name=\"proClass\" value=\"app\" />应用程序&nbsp&nbsp\r\n" +
		"					<input type=\"radio\" name=\"proClass\" value=\"applet\" />小程序\r\n" +
		"				</div>\r\n" +
		"			</div>\r\n" +
		"			<div style=\"width: 598px;height: 30px;line-height:30px;border-style:groove;border-width:1px;border-color:#ffffff'\">\r\n" +
		"				<div style=\"width: 109px;height: 28px;float:left;text-align: left;padding-left:9px; \">项目状态：</div>\r\n" +
		"				<div style=\"width: 480px;height: 28px;float:right;\">\r\n" +
		"					<input type=\"radio\" name=\"proState\" value=\"edit\" checked=\"checked\"/>编辑&nbsp&nbsp&nbsp&nbsp&nbsp&nbsp\r\n" +
		"					<input type=\"radio\" name=\"proState\" value=\"test\" />测试&nbsp&nbsp&nbsp&nbsp&nbsp&nbsp&nbsp&nbsp&nbsp\r\n" +
		"					<input type=\"radio\" name=\"proState\" value=\"finish\" />完成\r\n" +
		"				</div>\r\n" +
		"			</div>\r\n" +
		"			<div style=\"width: 598px;text-align: center;height: 30px;line-height:30px;border-style:groove;border-width:1px;border-color:#ffffff'\" onclick=\"addProject()\">确认</div>";


	document.getElementById("concent").innerHTML = text;

}

/* 显示隐藏项目子分支 */
function tigger(data) {

	if (getComputedStyle(data.nextSibling).display == "none") {
		data.parentElement.style.height = "120px";
		data.nextSibling.style.display = "block";
		data.nextSibling.nextSibling.style.display = "block";
		data.nextSibling.nextSibling.nextSibling.style.display = "block";
	} else if (getComputedStyle(data.nextSibling).display == "block") {
		data.parentElement.style.height = "30px";
		data.nextSibling.style.display = "none";
		data.nextSibling.nextSibling.style.display = "none";
		data.nextSibling.nextSibling.nextSibling.style.display = "none";
	}

	//alert(data.style.display);

	//data.parentElement.style.height = "120px";
	//data.nextSibling.style.display = "block";
	//data.nextSibling.nextSibling.style.display = "block";
	//data.nextSibling.nextSibling.nextSibling.style.display = "block";

}
/* 查询项目详情 */
function selectProject() {
	var url = "selectProject";
	var param = "";
	if (window.XMLHttpRequest) {
		xmlhttp = new XMLHttpRequest();
	} else {
		xmlhttp = new ActiveXObject("Microsoft.XMLHTTP");
	}
	xmlhttp.open("POST", http + url, true);
	xmlhttp.setRequestHeader("Content-type", "application/x-www-form-urlencoded; charset=utf-8");
	xmlhttp.send(param);
}


/* 添加项目 */
function addProject() {

	var userId = document.getElementById("user").getAttribute("data-userId");
	var projectName = document.getElementsByName("proName")[0].value;
	var projectDesc = document.getElementsByName("proDesc")[0].value;
	var projectClass;
	var projectState;
	var radio = document.getElementsByName("proClass");
	for (var i = 0; i < radio.length; i++) {
		if (radio[i].checked) {
			projectClass = radio[i].value;
		}
	}
	radio = document.getElementsByName("proState");
	for (var i = 0; i < radio.length; i++) {
		if (radio[i].checked) {
			projectState = radio[i].value;
		}
	}

	if (userId == "") {
		alert("请登录");
		return;
	}

	if (projectName == "") {
		alert("项目名不可为空");
		return;
	}
	var url = "addProject";
	var param = "projectName=" + projectName + "&userId=" + userId + "&projectClass=" + projectClass +
		"&projectState=" + projectState + "&projectDesc=" + projectDesc;
	alert(param);
	if (window.XMLHttpRequest) {
		xmlhttp = new XMLHttpRequest();
	} else {
		xmlhttp = new ActiveXObject("Microsoft.XMLHTTP");
	}
	xmlhttp.open("POST", http + url, true);
	xmlhttp.setRequestHeader("Content-type", "application/x-www-form-urlencoded; charset=utf-8");
	xmlhttp.send(param);
	xmlhttp.onreadystatechange = function() {
		if (xmlhttp.readyState == 4 && xmlhttp.status == 200) {
			if (xmlhttp.responseText > 0) {
				var text = "";
				text = text + "<div class='listNames' data-project='" + xmlhttp.responseText +
					"' style='height:30px; background-color:#70B0D4;border-style:groove;border-width:1px;border-color:#ffffff'>";
				text = text +
					"<div class='listName' onclick='tigger(this)' style='height:30px; line-height:30px; text-align: left;padding-left:9px; ' >" +
					projectName + "</div>";
				text = text + "</div>";
				text = text +
					"<div class=\"page\" onclick=\"pageList(this)\" style='height:30px; line-height:30px; text-align: left;padding-left:18px; ' hidden>页面</div><div class=\"interface\" style='height:30px; line-height:30px; text-align: left;padding-left:18px; ' onclick=\"serverList(this)\" hidden>服务</div><div class=\"database\" style='height:30px; line-height:30px; text-align: left;padding-left:18px; ' onclick=\"dataList(this)\" hidden>数据</div>";

				var namesLength = document.getElementsByClassName("listNames").length;
				if (namesLength > 0) {
					document.getElementsByClassName("listNames")[namesLength - 1].insertAdjacentHTML("afterend",
						text);
				} else {
					document.getElementById("list").insertAdjacentHTML("afterbegin", text);

				}

			} else {
				alert("添加失败");
			}

		}
	}

}

function pageList(data) {
	
	
}

function serverList(data) {

}

function dataList(data) {

}

/* 更新项目 */
function updateProject() {
	getHttpRequest("updateProject", function() {


		console.log(xmlhttp.responseText);
	});
}

/* 删除项目 */
function deleteProject() {
	var http = "http://127.0.0.1:8888/";
	var xmlhttp;
	var url = "deleteProject?projectId=8";
	if (window.XMLHttpRequest) {
		xmlhttp = new XMLHttpRequest();
	} else {
		xmlhttp = new ActiveXObject("Microsoft.XMLHTTP");
	}
	xmlhttp.open("GET", http + url, true);
	xmlhttp.setRequestHeader("Content-Type", "application/x-www-form-urlencoded; charset=utf-8");
	xmlhttp.send();
	xmlhttp.onreadystatechange = function() {
		if (xmlhttp.readyState == 4 && xmlhttp.status == 200) {
			console.log(xmlhttp.responseText);
		}
	}

}



/* 查询用户列表 */

/* 用户详情 */

/* 添加用户 */

/* 更新用户 */

/* 删除用户 */

/* 查询权限列表 */

/* 查询用户权限 */

/* 更新用户权限 */

/* 查询身份列表 */

/* 查询身份详情 */

/* 添加身份 */

/* 更改身份 */

/* 删除身份 */

/* 查询用户身份列表 */

/* 添加用户身份 */

/* 更新用户身份 */

/* 删除用户身份 */

/* 查询页面列表 */

/* 查询页面详情 */

/* 添加页面 */

/* 更新页面 */

/* 删除页面 */

/* 页面样式列表 */

/* 页面样式详情 */

/* 添加页面样式 */

/* 更新页面样式 */

/* 删除页面样式 */

/* 查询样式交互列表 */

/* 查询样式交互详情 */

/* 添加样式交互 */

/* 更新样式交互 */

/* 删除样式交互 */

/* 查询项目参数类型列表 */

/* 查询项目参数类型详情 */

/* 添加项目参数类型 */

/* 更新项目参数类型 */

/* 删除项目参数类型 */

/* 查询项目接口方法列表 */

/* 查询项目接口方法详情 */

/* 新增项目接口方法 */

/* 更新项目接口方法 */

/* 删除项目接口方法 */

/* 查询项目SQL列表 */

/* 查询项目SQL详情 */

/* 新增项目SQL */

/* 更新项目SQL */

/* 删除项目SQL */

/* 查询项目SQL方法列表 */

/* 查询项目SQL方法详情 */

/* 添加项目SQL方法 */

/* 更新项目SQL方法 */

/* 删除项目SQL方法 */

/* 查询项目工具方法列表 */

/* 查询项目工具方法详情 */

/* 添加项目工具方法 */

/* 更新项目工具方法 */

/* 删除项目工具方法 */

/* 查询数据库列表 */

/* 查询数据库详情 */

/* 新增数据库 */

/* 更新数据库 */

/* 删除数据库 */

/* 查询视图列表 */

/* 查询视图详情 */

/* 新增视图 */

/* 更新视图 */

/* 删除视图 */

/* 查询函数列表 */

/* 查询函数详情 */

/* 新增函数 */

/* 更新函数 */

/* 删除函数 */

/* 查询存储过程列表 */

/* 查询存储过程详情 */

/* 新增存储过程 */

/* 更新存储过程 */

/* 删除存储过程 */

/* 查询事物列表 */

/* 查询事物详情 */

/* 新增事物 */

/* 更新事物 */

/* 删除事物 */

/* 查询定时器列表 */

/* 查询定时器详情 */

/* 新增定时器 */

/* 更新定时器 */

/* 删除定时器 */

/* 查询表列表 */

/* 查询表详情 */

/* 新增表 */

/* 更新表 */

/* 删除表 */

/* 查询文件列表 */

/* 查询文件详情 */

/* 添加文件 */

/* 更新文件 */

/* 删除文件 */

/* 生成文件 */

/* 下载文件 */

/* 查询测试项目列表 */

/* 查询测试项目详情 */

/* 添加项目测试 */

/* 更新项目测试 */

/* 删除项目测试 */

























/* 布局  */
function layout() {

	/* 当前浏览器高度 */
	var height = window.innerHeight || document.documentElement.clientHeight || document.body.clientHeight;
	/* 当前浏览器宽度 */
	var width = window.innerWidth || document.documentElement.clientWidth || document.body.clientWidth;

	var headerHeight = 34;
	var listWidth = 150;

	/* header */
	document.getElementById("header").style.height = headerHeight + "px";
	document.getElementById("header").style.width = width + "px";
	/* position 属性指定了元素的定位类型。 */
	document.getElementById("header").style.position = "absolute";
	document.getElementById("header").style.left = "0px";
	document.getElementById("header").style.top = "0px";
	/* 设置背景色 */
	document.getElementById("header").style.backgroundColor = "red";
	/* overflow属性指定如果内容溢出一个元素的框，会发生什么。 */
	document.getElementById("header").style.overflow = "auto";

	/* list */
	document.getElementById("list").style.height = height - headerHeight + "px";
	document.getElementById("list").style.width = listWidth + "px";
	document.getElementById("list").style.position = "absolute";
	document.getElementById("list").style.left = "0px";
	document.getElementById("list").style.top = headerHeight + "px";
	document.getElementById("list").style.overflow = "auto";
	document.getElementById("list").style.backgroundColor = "white";

	/* concent */
	document.getElementById("concent").style.height = height - headerHeight + "px";
	document.getElementById("concent").style.width = width - listWidth + "px";
	document.getElementById("concent").style.position = "absolute";
	document.getElementById("concent").style.left = listWidth + "px";
	document.getElementById("concent").style.top = headerHeight + "px";
	document.getElementById("concent").style.overflow = "auto";
	document.getElementById("concent").style.backgroundColor = "grey";
}
