var add = document.getElementById('add');
var form = document.getElementById("form1");
var form2 = document.getElementById("form2");


function open_log() {
	document.getElementById('bg').style.display = 'block';
	document.getElementById('log').style.display = 'block';
}

function close_log() {
	document.getElementById('bg').style.display = 'none';
	document.getElementById('log').style.display = 'none';
}

function close() {
	document.getElementById('bg').style.display = 'none';
	document.getElementById('log').style.display = 'none';
}



new Vue({
	el: '#body',
	methods: {
		onChange(event) {
			let prizeName = document.getElementById('prizeName').value;
			//let prizeType = document.getElementById('prizeType').value;
			var x = document.getElementById("prizeType").selectedIndex;
			let prizeType = document.getElementsByTagName("option")[x].value;
			var x = document.getElementById("userCategory").selectedIndex;
			let userCategory = document.getElementsByTagName("option")[x].value;
			let probability = document.getElementById('probability').value;
			let prizePhase = document.getElementById('prizePhase').value;
			var prizeStatus = $("input[name='st']:checked").val();
			//let prizeStatus = document.getElementById('prizeStatus').value;
			console.log(prizeStatus)
			//let userCategory = document.getElementById('userCategory').value;
let userName = localStorage.getItem("userAccount");
			var url = "http://192.168.1.3:8080/prize/add?prizeName=" + prizeName + "&prizeType=" + prizeType +
				"&probability=" + probability + "&prizePhaseAll=" + prizePhase + "&prizeStatus=" + prizeStatus +
				"&userCategory=" + userCategory;
			var _this = this;
			var image = event.target.files[0];
			//console.log(image);
			let formData = new FormData()
			formData.append('image', image)
			axios({
				method: 'POST',
				url: url,
				data: formData,
				headers: {
					'Access-Token': userName
				}
			}).then(function(resp) {
				console.log(resp.data.code);
				if (resp.data.code === 1) {
					//console.log(resp.data);
					_this.$message.success('上传成功');
					//alert("上传成功");
					close_log();
					//xs()

				} else {
					//查询失败
					_this.$message.error(resp.data.msg)
					close_log();
				}
			})
		}
	},
})







function del(id, userCategory) {
let userName = localStorage.getItem("userAccount");
	let sz = {
		prizeId: id,
		userCategory: userCategory,
	}
	let checkArr = []
	checkArr.push(sz)
	//console.log(sz)
	axios({
		method: "post",
		url: "http://192.168.1.3:8080/prize/delete",
		data: checkArr,
		headers: {
		     'Access-Token': userName
		  }
	}).then(function(response) {

		if (response.data.code === 1) {
			xs();
			

		} else {
			//查询失败
			
		}
	}).catch((error) => {
		console.log(error);
	})
}


function xg(id, userCategory) {
	let userName = localStorage.getItem("userAccount");
	document.getElementById('bg').style.display = 'block';
	document.getElementById('form2').style.display = 'block';
	axios({
		mathod: "get",
		url: "http://192.168.1.3:8080/prize/select/id?prizeId=" + id + "&userCategory=" + userCategory,
		headers: {
		     'Access-Token': userName
		  }
	}).then(function(response) {
		let prize = response.data.data;
		let prizeName = response.data.data.prizeName;
		let prizeType = response.data.data.prizeType;
		let probability = response.data.data.probability;
		let prizePhase = response.data.data.prizePhaseAll;
		let prizeStatus = response.data.data.prizeStatus;
		let prizeUrl = response.data.data.prizeUrl;

		document.getElementById('prizeName1').value = prizeName;
		var x = document.getElementById("prizeType1").selectedIndex;
		let prizeType1 = document.getElementsByTagName("option")[x].value;
		//document.getElementById('prizeType1').value = prizeType;
		document.getElementById('probability1').value = probability;
		document.getElementById('prizePhase1').value = prizePhase;
		//document.getElementById('prizeStatus1').value = prizeStatus;
		document.getElementById('prizeid1').value = id;
	//console.log(document.getElementById('prizeid1').value);
		document.getElementById('userCategory1').value = userCategory;


	})


}



function qdxg() {
let userName = localStorage.getItem("userAccount");
	let Name = document.getElementById('prizeName1').value;
	let Type = document.getElementById('prizeType1').value;
	let probability = document.getElementById('probability1').value;
	let Phase = document.getElementById('prizePhase1').value;
	var Status = $("input[name='st1']:checked").val();
	let id = document.getElementById('prizeid1').value;
	let userCategory = document.getElementById('userCategory1').value;
	success_prompt("修改成功");
	let data = {
		"prizeName": Name,
		"prizeType": Type,
		"probability": probability,
		"prizePhaseAll": Phase,
		"prizeStatus": Status,
		"prizeId": id,
		"userCategory": userCategory
	};
	
	console.log(data)
	axios({
		method: "post",
		url: 'http://192.168.1.3:8080/prize/update',
		data: data,
		headers: {
		     'Access-Token': userName
		  }
	}).then(function(response) {
		console.log(response.data)
		
	})
}





function jump() {
	let page = document.getElementById('page').value;
	let size = document.getElementById('msg').value;
	var maxpage = document.getElementById('totalpage').value;
	if(page > maxpage){
		document.getElementById("mytable").innerHTML = "查询为空";
		
	}
	xs();

}

function last() {

	var page = document.getElementById('page');
	page.value = parseInt(page.value)-1;
	let size = document.getElementById('msg').value;

	//console.log(page.value)
let userName = localStorage.getItem("userAccount");

	axios({
		mathod: "get",
		url: "http://192.168.1.3:8080/prize/select/pager?page=" + page.value + "&size=" + size,
		headers: {
		     'Access-Token': userName
		  }
	}).then(function(response) {
		
		let data = response.data.data.data;
		let tableData = "<tr>" +
			"<td id='photo'>奖品图片</td>" +
			"<td id='nm'>奖品名称</td>" +
			"<td>奖品总数</td>" +
			"<td>剩余数量</td>" +
			"<td>奖品类型</td>" +
			"<td>创建时间</td>" +
			"<td>更新日期</td>" +
			"<td>奖品概率</td>" +
			"<td>人员类型</td>" +
			"<td>奖品状态</td>" +
			"<td>操作</td>" +

			"</tr>";


		for (var i = 0; i < data.length; i++) {
			let result = data[i];
			tableData = tableData + "<tr>" +
				"<td class='image-container' id='" + result.prizeUrl + "'>" + result.prizeUrl + "</td>" +
				"<td>" + result.prizeName + "</td>" +
				"<td>" + result.prizePhaseAll + "</td>" +
				"<td>" + result.prizePhase + "</td>" +
				"<td>" + result.prizeType + "</td>" +
				"<td>" + result.createTime + "</td>" +
				"<td>" + result.updateTime + "</td>" +
				"<td>" + result.probability + "</td>" +
				"<td>" + result.userCategory + "</td>" +
				"<td>" + result.prizeStatus + "</td>" +
				"<td><button onclick='xg(" + result.prizeId + ',' + result.userCategory + ")' data-type='" +
				result.prizeId + ',' + result.userCategory + "'>修改</button> <button onclick='del(" + result
				.prizeId + ',' + result.userCategory + ")' data-type='" + result.prizeId + ',' + result.userCategory + 
				"'>删除</button></td>" +
				"</tr>";
			document.getElementById("mytable").innerHTML = tableData;
			tp();
			
		}
		if (response.data.code === 1) {
			
			
		} else {
			console.log(response.data.msg)
		}
		
	}).catch((error) => {
		page.value = parseInt(page.value)+1;
	})

}

function next() {
	let userName = localStorage.getItem("userAccount");
	var page = document.getElementById('page');
	page.value = parseInt(page.value)+1;
	let size = document.getElementById('msg').value;
	

	//console.log(page.value)

	axios({
		mathod: "get",
		url: "http://192.168.1.3:8080/prize/select/pager?page=" + page.value + "&size=" + size,
		headers: {
		     'Access-Token': userName
		  }
	}).then(function(response) {
		let data = response.data.data.data;
		let tableData = "<tr>" +
			"<td id='photo'>奖品图片</td>" +
			"<td id='nm'>奖品名称</td>" +
			"<td>奖品总数</td>" +
			"<td>剩余数量</td>" +
			"<td>奖品类型</td>" +
			"<td>创建时间</td>" +
			"<td>更新日期</td>" +
			"<td>奖品概率</td>" +
			"<td>人员类型</td>" +
			"<td>奖品状态</td>" +
			"<td>操作</td>" +

			"</tr>";


		for (var i = 0; i < data.length; i++) {
			let result = data[i];

			//console.log(result);
			tableData = tableData + "<tr>" +
				"<td class='image-container' id='" + result.prizeUrl + "'>" + result.prizeUrl + "</td>" +
				"<td>" + result.prizeName + "</td>" +
				"<td>" + result.prizePhaseAll + "</td>" +
				"<td>" + result.prizePhase + "</td>" +
				"<td>" + result.prizeType + "</td>" +
				"<td>" + result.createTime + "</td>" +
				"<td>" + result.updateTime + "</td>" +
				"<td>" + result.probability + "</td>" +
				"<td>" + result.userCategory + "</td>" +
				"<td>" + result.prizeStatus + "</td>" +
				"<td><button onclick='xg(" + result.prizeId + ',' + result.userCategory + ")' data-type='" +
				result.prizeId + ',' + result.userCategory + "'>修改</button> <button onclick='del(" + result
				.prizeId + ',' + result.userCategory + ")' data-type='" + result.prizeId + ',' + result.userCategory + 
				"'>删除</button></td>" +
				"</tr>";
			document.getElementById("mytable").innerHTML = tableData;
			tp();
		}
		if (response.data.code === 1) {
		
			
		} else {
			console.log(response.data.msg)
		}
	}).catch((error) => {
		console.log(error);
		page.value = parseInt(page.value)-1;
	})

}

window.onload = function() {
	
let userName = localStorage.getItem("userAccount");
				var zhanghao =document.getElementById('zhanghao');
				zhanghao.innerHTML=(userName);
xs();

}


function xs() {
	let page = document.getElementById('page').value;
	let size = document.getElementById('msg').value;
	let userName = localStorage.getItem("userAccount");
	axios({
		mathod: "get",
		url: "http://192.168.1.3:8080/prize/select/pager?page=" + page + "&size=" + size,
		headers: {
		     'Access-Token': userName
		  }
	}).then(function(response) {
		//console.log(response)
		if (response.data.code === 0) {
			window.location="403.html"
			}
		let data = response.data.data.data;
		let all = response.data.data.total;
		//console.log(all);
		var total = document.getElementById('total');
		total.innerHTML=(all);
		let allpage = Math.ceil(all/size);
		//console.log(allpage);
		var totalpage = document.getElementById('totalpage');
		totalpage.innerHTML=(allpage);
		let tableData = "<tr>" +
			"<td id='photo'>奖品图片</td>" +
			"<td id='nm'>奖品名称</td>" +
			"<td>奖品总数</td>" +
			"<td>剩余数量</td>" +
			"<td>奖品类型</td>" +
			"<td>创建时间</td>" +
			"<td>更新日期</td>" +
			"<td>奖品概率</td>" +
			"<td>人员类型</td>" +
			"<td>奖品状态</td>" +
			"<td>操作</td>" +

			"</tr>";


		for (var i = 0; i < data.length; i++) {
			let result = data[i];

			//console.log(result);
			tableData = tableData + "<tr>" +
				"<td class='image-container' id='" + result.prizeUrl + "'>" + result.prizeUrl + "</td>" +
				"<td>" + result.prizeName + "</td>" +
				"<td>" + result.prizePhaseAll + "</td>" +
				"<td>" + result.prizePhase + "</td>" +
				"<td>" + result.prizeType + "</td>" +
				"<td>" + result.createTime + "</td>" +
				"<td>" + result.updateTime + "</td>" +
				"<td>" + result.probability + "</td>" +
				"<td>" + result.userCategory + "</td>" +
				"<td>" + result.prizeStatus + "</td>" +
				"<td><button onclick='xg(" + result.prizeId + ',' + result.userCategory + ")' data-type='" +
				result.prizeId + ',' + result.userCategory + "'>修改</button> <button onclick='del(" + result
				.prizeId + ',' + result.userCategory + ")' data-type='" + result.prizeId + ',' + result
				.userCategory +
				"'>删除</button></td>" +
				"</tr>";
			document.getElementById("mytable").innerHTML = tableData;
			tp();
			
		}
		
	})


}


function tp() {
	let userName = localStorage.getItem("userAccount");
var tds = document.getElementById("mytable").getElementsByTagName("tr");
	//便利tr
	var photo1 =[];
	for (var i = 1; i < tds.length; i++) {
		//获取节点
		var td = tds[i].getElementsByTagName("td")[0];
		//console.log(td);
		//获取节点内容
		var value = td.innerHTML;
		
		//清除节点内容
		td.innerHTML = "";
		
	}
	//console.log(value);
	axios({
		mathod: "get",
		url: "http://192.168.1.3:8080//media/download?fileName=" + value,
		responseType: 'blob',
	headers: {
	     'Access-Token': userName
	  }
	}).then(function(response) {
	var tdimg = document.getElementById(value);
	//console.log(response)
	//var tdimg = document.getElementsByClassName('image-container') [1];
		//console.log(tdimg)
		tdimg.innerHTML = "";
		var img = document.createElement("img");
		const blob = new Blob([response.data], {
			type: response.data.type
		}); // 保存文件流为 Blob
		const imageUrl = (window.URL || window.webkitURL).createObjectURL(blob);
		img.src = imageUrl;
		tdimg.appendChild(img);
		//console.log(tdimg);
		
		//console.log(img);
	}).catch((error) => {
		console.log(error);
	})


}





/* function init(value) {
	axios({
		mathod: "get",
		url: "http://192.168.1.3:8080//media/download?fileName=" + value,
		responseType: 'blob'

	}).then(function(response) {

	
		const blob = new Blob([response.data], {
			type: response.data.type
		}); // 保存文件流为 Blob
		const imageUrl = (window.URL || window.webkitURL).createObjectURL(blob);
		return imageUrl;
		
	}).catch((error) => {
		console.log(error);
	})
}
 */


function search() {
	let userName = localStorage.getItem("userAccount");
	let name = document.getElementById('name').value;
	var y = document.getElementById("prizeType2").selectedIndex;
	let prizeType = document.getElementsByTagName("option")[y].value;

	data2 = {
		"prizeName": name,
		"prizeType": prizeType,
	}
	axios({
		method: "post",
		url: "http://192.168.1.3:8080/prize/select/like",
		data: data2,
		headers: {
		     'Access-Token': userName
		  }
	}).then(function(response) {
		let data = response.data.data;
		let tableData = "<tr>" +
			"<td id='photo'>奖品图片</td>" +
			"<td id='nm'>奖品名称</td>" +
			"<td>奖品总数</td>" +
			"<td>剩余数量</td>" +
			"<td>奖品类型</td>" +
			"<td>创建时间</td>" +
			"<td>更新日期</td>" +
			"<td>奖品概率</td>" +
			"<td>人员类型</td>" +
			"<td>奖品状态</td>" +
			"<td>操作</td>" +
			"</tr>";


		for (var i = 0; i < data.length; i++) {
			let result = data[i];
			// console.log(result);
			tableData = tableData + "<tr>" +
				"<td class='image-container' id='" + result.prizeUrl + "'>" + result.prizeUrl + "</td>" +
				"<td>" + result.prizeName + "</td>" +
				"<td>" + result.prizePhaseAll + "</td>" +
				"<td>" + result.prizePhase + "</td>" +
				"<td>" + result.prizeType + "</td>" +
				"<td>" + result.createTime + "</td>" +
				"<td>" + result.updateTime + "</td>" +
				"<td>" + result.probability + "</td>" +
				"<td>" + result.userCategory + "</td>" +
				"<td>" + result.prizeStatus + "</td>" +
				"<td><button onclick='xg(" + result.prizeId + ',' + result.userCategory + ")' data-type='" +
				result.prizeId + ',' + result.userCategory + "'>修改</button> <button onclick='del(" + result
				.prizeId + ',' + result.userCategory + ")' data-type='" + result.prizeId + ',' + result
				.userCategory +
				"'>删除</button></td>" +
				"</tr>";
			document.getElementById("mytable").innerHTML = tableData;
			tp();
		}
		
		//console.log(data)
		if (data.length === 0) {
			
				console.log(1111111)
				document.getElementById("mytable").innerHTML = data;
			alert('查询为空');
			
		}

	})
}


function tc(){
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
			window.location.href="login2.html"
			
		} else {
		 alert(res.msg)
		}
	})
}
