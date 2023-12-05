
function dl(){
	let username = document.getElementById('username').value;
	let password = document.getElementById('password').value;
	localStorage.setItem('userAccount', username);
	localStorage.setItem('Password', password);
	let userName = localStorage.getItem("userAccount");
	let pass= localStorage.getItem("Password");
	alert("Welcome " + userName);
	let yonghu = {
		userAccount: username,
		password: password,
		
	}
		
	axios({
		method: "post",
		url: "http://192.168.1.3:8080/user/login",
		data: yonghu,
		headers: {
		     'Access-Token': userName
		  }
	}).then(function(response) {
		let res = response.data;
	
		if (response.data.code === 1) {
			
			window.location.href="3.html";
	
		} else {
		 alert(res.msg)
		}
	}).catch((error) => {
		console.log(error);
	})

}



function back(){
	window.location.href="3.html";
}


function finish(){
	window.location.href="login3.html";
}


function gx(){
	let username = document.getElementById('username').value;
	let userId = document.getElementById('userId').value;
	 let iphoneNum = document.getElementById('iphoneNum').value;
	 let password = document.getElementById('password').value;
	 let email = document.getElementById('email').value;
	 localStorage.setItem('userAccount', username);
	 localStorage.setItem('Id', userId);
	 localStorage.setItem('Password', password);
	 localStorage.setItem('iphone', iphoneNum);
	 let userName = localStorage.getItem("userAccount");
	 let Userid = localStorage.getItem("Id");
	 let pass= localStorage.getItem("Password");
	 let num = localStorage.getItem("iphone");
	 let Data={
		 userAccount:userName,
		 userName:Userid,
		 iphoneNum:num,
		 email: email,
		 password:pass
	 }
	 
	 console.log(Data)
	 
	 axios({
	 	method: 'put',
	 	url: "http://192.168.1.3:8080/user/update",
		data:Data,
		headers: {
		     'Access-Token': userName
		  }
	 }).then(function(response) {
	 	console.log(response)
	 	let res = response.data;
	 	console.log(res)
	 
	 	if (response.data.code === 1) {
	 		alert("更新成功")
	 		window.location.href="3.html";
	 	} else {
	 	 alert(res.msg)
	 	}
	 })
	 
	 
}