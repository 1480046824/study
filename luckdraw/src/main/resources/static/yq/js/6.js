var form = document.getElementById("form1");

function open_log() {
	document.getElementById('bg').style.display = 'block';
	document.getElementById('log').style.display = 'block';
}

function close_log() {
	document.getElementById('bg').style.display = 'none';
	document.getElementById('log').style.display = 'none';
	var input_null = document.getElementsByTagName("input");
	for (i = 0; i < input_null.length; i++) {
		input_null[i].checked = false;
	}
}

function close_log2() {
	document.getElementById('bg2').style.display = 'none';
	document.getElementById('log2').style.display = 'none';
	
}


window.onload = function() {
	yongh();
	let userName = localStorage.getItem("userAccount");
	var zhanghao = document.getElementById('zhanghao');
	zhanghao.innerHTML = (userName);
//yz();

}

function tz(){
	let page = document.getElementById('pag').value;
	let size = document.getElementById('mg').value;
	let maxpage = document.getElementById('allpag').value;
	yongh();
}

function yz(){
			let userName = localStorage.getItem("userAccount");
			axios({
				method: "get",
				url: "http://192.168.1.3:8080/user/logout?userAccount=" + userName,
				headers: {
				     'Access-Token': userName,
				  }
			}).then(function(response) {
				console.log(response)
				let res = response.data;
			
				if (response.data.code === 0) {
					
						window.location.href="login2.html"
					
					
					
				}
			})
		}
		
		

function yongh() {
	let page = document.getElementById('pag').value;
	let size = document.getElementById('mg').value;

	let userName = localStorage.getItem("userAccount");
	axios({
		method: "get",
		url: "http://192.168.1.3:8080/user/select/pager?page=" + page + "&size=" + size,
		headers: {
			'Access-Token': userName
		}

	}).then(function(response) {
		if (response.data.code == 0) {
			console.log(response.data.code)
			alert(response.data.msg);
			document.getElementById("yhtable").innerHTML = response.data.msg;
		}
		
		if (response.data.code == 1) {	
			
		let prize = response.data.data.data;
		//console.log(prize)
		if(prize.length == 0){
			document.getElementById("yhtable").innerHTML = "此页为空";
		}
		var a = response.data.data.total;
		var total = document.getElementById('total');
		total.innerHTML=(a);
		let allpage = Math.ceil(a/size);
		var totalpage = document.getElementById('allpag');
		allpag.innerHTML=(allpage);
		let tbData = "<tr>" +
			"<td>序号</td>" +
			"<td>用户账号</td>" +
			"<td>用户Id</td>" +
			"<td>用户姓名</td>" +
			"<td>联系电话</td>" +
			"<td>人员类型</td>" +
			"<td>密码</td>" +
			"<td>用户权限</td>" +
			"</tr>";

		for (var i = 0; i < prize.length; i++) {

			let record = prize[i];
			//console.log(record)
			tbData = tbData + "<tr>" +
				"<td>" + i + "</td>" +
				"<td>" + record.userAccount + "</td>" +
				"<td>" + record.userId + "</td>" +
				"<td>" + record.userName + "</td>" +
				"<td>" + record.iphoneNum + "</td>" +
				"<td>" + record.userCategory + "</td>" +
				"<td>" + record.password + "</td>" +
				"<td> <button onclick=ck('" + record.userAccount + "','" + record.userId + "') data-type='" +
				record.userAccount + ',' + record.userId + "'>查看</button> <button onclick=change('" + record.userAccount + "','" + record.userId + "') >修改</button> <button onclick=del('" + record.userId + "') >删除</button> </td>" +
				"</tr>";
			//console.log(tbData);
			document.getElementById("yhtable").innerHTML = tbData;
			
		}

		var oTable = document.getElementById("yhtable");
		for (var i = 1; i < oTable.rows.length; i++) {
			oTable.rows[i].cells[0].innerHTML = (i);
		}
		}
		
	})
}


function del(id){
	let userName = localStorage.getItem("userAccount");
	let ids =[id];
	axios({
		method: "DELETE",
		url: "http://192.168.1.3:8080/user/delete?ids=" + ids,
		headers: {
			'Access-Token': userName
		},
	}).then(function(response){
		if (response.data.code == 0) {
			console.log(response.data.code)
			alert(response.data.msg);
		}
		yongh();
	})
}


function ck(Account, id) {
	//console.log(Account)
	
	var zh = document.getElementById('Account');
	zh.value = Account;
	let userName = localStorage.getItem("userAccount");
	axios({
		mathod: "get",
		url: "http://192.168.1.3:8080/auth/select",
		headers: {
			'Access-Token': userName
		}
	}).then(function(response) {
		if(response.data.code == 1){
			document.getElementById('bg').style.display = 'block';
			document.getElementById('log').style.display = 'block';
			//console.log(response);
			let data = response.data.data;
			//console.log(data.length);
			let Data = "权限:";
			for (i = 0; i < data.length; i++) {
				let auth = data[i];
				//console.log(auth)
				Data = Data + "<input type='checkbox' id='" + auth.authId + "'>" +
					"<label for='auth.authId'>" + auth.authName + "</label>" + "<br>";
				document.getElementById("allqx").innerHTML = Data;
			
			}
			//console.log(Data);
		}

	})



	axios({
		mathod: "get",
		url: "http://192.168.1.3:8080/user/select/userAuth?userAccount=" + Account,
		headers: {
			'Access-Token': userName
		}
	}).then(function(response) {
		let data = response.data.data;
		console.log(data)

		var input_null = document.getElementsByTagName("input");
		for (i = 0; i < data.length; i++) {
			let auth = data[i];
			//console.log(auth.authId);
			if (auth.authId == 24) {
				input_null[3].checked = true;
			} else if (auth.authId == 25) {
				input_null[4].checked = true;
			} else if (auth.authId == 26) {
				input_null[5].checked = true;
			} else if (auth.authId == 27) {
				input_null[6].checked = true;
			} else if (auth.authId == 28) {
				input_null[7].checked = true;
			} else if (auth.authId == 29) {
				input_null[8].checked = true;
			} else if (auth.authId == 30) {
				input_null[9].checked = true;
			} else if (auth.authId == 31) {
				input_null[10].checked = true;
			} else if (auth.authId == 32) {
				input_null[11].checked = true;
			} else if (auth.authId == 33) {
				input_null[12].checked = true;
			} else if (auth.authId == 34) {
				input_null[13].checked = true;
			} else if (auth.authId == 35) {
				input_null[14].checked = true;
			} else if (auth.authId == 36) {
				input_null[15].checked = true;
			} else if (auth.authId == 37) {
				input_null[16].checked = true;
			} else if (auth.authId == 38) {
				input_null[17].checked = true;
			} else if (auth.authId == 39) {
				input_null[18].checked = true;
			} else if (auth.authId == 40) {
				input_null[19].checked = true;
			}else if (auth.authId == 54) {
				input_null[20].checked = true;
			} else {
				console.log(11111)
			}
		}
if(response.data.code==0){
				alert(response.data.msg);
				document.getElementById('bg').style.display = 'none';
				document.getElementById('log').style.display = 'none';
				//document.getElementById("allqx").innerHTML = response.data.msg;
			}
	})
}


function qd() {
	let userName = localStorage.getItem("userAccount");
	var input_null = document.getElementsByTagName("input");
	let account = document.getElementById('Account').value;
	alert("修改成功")
	console.log(account);
	let arr = [];
	Array.from($("input:not(#checkAll):checkbox:checked")).forEach(function(item) {
		//console.log($(item).attr("id"))
		let authId = $(item).attr("id");
		//console.log(arr)
		let ids = [authId];
		arr.push(authId);
		//console.log(arr);	
	})
	axios({
				method: "get",
				url: "http://192.168.1.3:8080/user/update/userAuth?userAccount=" + account + "&ids=" +
					arr,
				headers: {
					'Access-Token': userName
				}
			}).then(function(response) {
				console.log(response.data)
				
			})
	
}




function syy() {
	var pag = document.getElementById('pag');
	pag.value = parseInt(pag.value) - 1;
	let size = document.getElementById('mg').value;
	let userName = localStorage.getItem("userAccount");
	axios({
		method: "get",
		url: "http://192.168.1.3:8080/user/select/pager?page=" + pag.value + "&size=" + size,
		headers: {
			'Access-Token': userName
		}
	}).then(function(response) {
		let prize = response.data.data.data;
		console.log(prize)
		let tbData = "<tr>" +
			"<td>序号</td>" +
			"<td>用户账号</td>" +
			"<td>用户Id</td>" +
			"<td>用户姓名</td>" +
			"<td>联系电话</td>" +
			"<td>人员类型</td>" +
			"<td>密码</td>" +
			"<td>用户权限</td>" +
			"</tr>";

		for (var i = 0; i < prize.length; i++) {

			let record = prize[i];
			//console.log(record)
			tbData = tbData + "<tr>" +
				"<td>" + i + "</td>" +
				"<td>" + record.userAccount + "</td>" +
				"<td>" + record.userId + "</td>" +
				"<td>" + record.userName + "</td>" +
				"<td>" + record.iphoneNum + "</td>" +
				"<td>" + record.userCategory + "</td>" +
				"<td>" + record.password + "</td>" +
				"<td><button onclick=ck('" + record.userAccount + "','" + record.userId + "') data-type='" +
				record.userAccount + ',' + record.userId + "'>查看</button> <button onclick=change('" + record.userAccount + "','" + record.userId + "') >修改</button> <button onclick=del('" + record.userId + "') >删除</button> </td>" +
				"</tr>";
			//console.log(tbData);
			document.getElementById("yhtable").innerHTML = tbData;
		}
		if (response.data.code === 1) {
			var oTable = document.getElementById("yhtable");
			for (var i = 1; i < oTable.rows.length; i++) {
				oTable.rows[i].cells[0].innerHTML = (i);
			}
			if (prize.length == 0) {
				pag.value = parseInt(pag.value) + 1;
			}

		} else {
			console.log(response.data.msg)
		}
	}).catch((error) => {
		pag.value = parseInt(pag.value) + 1;
	})
}

function xyy() {
	var pag = document.getElementById('pag');
	pag.value = parseInt(pag.value) + 1;
	let size = document.getElementById('mg').value;
	let userName = localStorage.getItem("userAccount");
	axios({
		method: "get",
		url: "http://192.168.1.3:8080/user/select/pager?page=" + pag.value + "&size=" + size,
		headers: {
			'Access-Token': userName
		}
	}).then(function(response) {
		let prize = response.data.data.data;
		//console.log(prize)
		let tbData = "<tr>" +
			"<td>序号</td>" +
			"<td>用户账号</td>" +
			"<td>用户Id</td>" +
			"<td>用户姓名</td>" +
			"<td>联系电话</td>" +
			"<td>人员类型</td>" +
			"<td>密码</td>" +
			"<td>用户权限</td>" +
			"</tr>";

		for (var i = 0; i < prize.length; i++) {

			let record = prize[i];
			console.log(record)
			tbData = tbData + "<tr>" +
				"<td>" + i + "</td>" +
				"<td>" + record.userAccount + "</td>" +
				"<td>" + record.userId + "</td>" +
				"<td>" + record.userName + "</td>" +
				"<td>" + record.iphoneNum + "</td>" +
				"<td>" + record.userCategory + "</td>" +
				"<td>" + record.password + "</td>" +
				"<td><button onclick=ck('" + record.userAccount + "','" + record.userId + "') data-type='" +
				record.userAccount + ',' + record.userId + "'>查看</button> <button onclick=change('" + record.userAccount + "','" + record.userId + "') >修改</button> <button onclick=del('" + record.userId + "') >删除</button> </td>" +
				"</tr>";
			//console.log(tbData);
			document.getElementById("yhtable").innerHTML = tbData;
		}
		if (response.data.code === 1) {
			var oTable = document.getElementById("yhtable");
			for (var i = 1; i < oTable.rows.length; i++) {
				oTable.rows[i].cells[0].innerHTML = (i);
			}
			if (prize.length == 0) {
				pag.value = parseInt(pag.value) - 1;
			}

		} else {
			console.log(response.data.msg)
		}
	}).catch((error) => {
		pag.value = parseInt(pag.value) - 1;
	})
}

function hunt1() {
	let size = document.getElementById('mg').value;
	let user = document.getElementById('userName').value;
	var x = document.getElementById("userCategory").selectedIndex;
	let userCategory = document.getElementsByTagName("option")[x].value;
	let userName = localStorage.getItem("userAccount");
	axios({
		method: "get",
		url: "http://192.168.1.3:8080/user/select/like?userName=" + user + "&userCategory=" + userCategory,
		headers: {
			'Access-Token': userName
		}
	}).then(function(response) {
		let prize = response.data.data;
		console.log(prize)
		var a = prize.length;
		var total = document.getElementById('total');
		total.innerHTML=(a);
		let allpage = Math.ceil(a/size);
		var totalpage = document.getElementById('allpag');
		allpag.innerHTML=(allpage);
		let tbData = "<tr>" +
			"<td>序号</td>" +
			"<td>用户账号</td>" +
			"<td>用户Id</td>" +
			"<td>用户姓名</td>" +
			"<td>联系电话</td>" +
			"<td>人员类型</td>" +
			"<td>密码</td>" +
			"<td>用户权限</td>" +
			"</tr>";

		for (var i = 0; i < prize.length; i++) {

			let record = prize[i];
			console.log(record)
			tbData = tbData + "<tr>" +
				"<td>" + i + "</td>" +
				"<td>" + record.userAccount + "</td>" +
				"<td>" + record.userId + "</td>" +
				"<td>" + record.userName + "</td>" +
				"<td>" + record.iphoneNum + "</td>" +
				"<td>" + record.userCategory + "</td>" +
				"<td>" + record.password + "</td>" +
				"<td><button onclick=ck('" + record.userAccount + "','" + record.userId + "') data-type='" +
				record.userAccount + ',' + record.userId + "'>查看</button> <button onclick=change('" + record.userAccount + "','" + record.userId + "') >修改</button> <button onclick=del('" + record.userId + "') >删除</button> </td>" +
				"</tr>";
			//console.log(tbData);
			document.getElementById("yhtable").innerHTML = tbData;
		}

		var oTable = document.getElementById("yhtable");
		for (var i = 1; i < oTable.rows.length; i++) {
			oTable.rows[i].cells[0].innerHTML = (i);
		}

		if (prize.length === 0) {

			console.log(1111111)
			document.getElementById("yhtable").innerHTML = "查询为空";
			alert('查询为空')
		}
	})
}

function change(Account, id){
	document.getElementById('bg2').style.display = 'block';
	document.getElementById('log2').style.display = 'block';
	var zhang = document.getElementById('Account2');
	zhang.value = Account;
	
}

function decide(){
	let account = document.getElementById('Account2').value;
	let userName = localStorage.getItem("userAccount");
	var x = document.getElementById("userCate").selectedIndex;
	let userCate = document.getElementsByTagName("option")[x].value;
	let Data={
			 userAccount:account,
			 userCategory:userCate,	 
	};
	axios({
		method: "put",
		url: "http://192.168.1.3:8080/user/update",
		data:Data,
		headers: {
			'Access-Token': userName
		}
	}).then(function(response) {
		console.log(response.data)
		if (response.data.code == 1) {
			document.getElementById('bg2').style.display = 'none';
			document.getElementById('log2').style.display = 'none';
			alert("修改成功")
		}
		})
}


function tc() {
	let userName = localStorage.getItem("userAccount");
	axios({
		method: "get",
		url: "http://192.168.1.3:8080/user/logout?userAccount=" + userName,
		headers: {
			'Access-Token': userName,
		}
	}).then(function(response) {
		console.log(response)
		let res = response.data;

		if (response.data.code === 1) {
			window.location.href = "login2.html"

		} else {
			alert(res.msg)
		}
	})
}