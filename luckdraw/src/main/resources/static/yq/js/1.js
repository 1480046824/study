/*                                            
                 九宫格位置                          
                0    1    2
    
                3   按钮  4
    
                5    6    7
            */
            //var lotteryBtn = document.getElementById('lotteryBtn');//抽奖按钮
            var lotteryLi = document.getElementsByClassName('item');//奖品
            var lotteryResult = document.getElementById('lotteryResult');//抽奖结果
    
            var directionArray = [0,1,2,4,7,6,5,3];//奖品li标签滚动的顺序，即抽奖转动方向
            var lotteryIndex = 0;//lotteryIndex用来存放得到的随机数，也就是抽中的奖品
            var lotteryStatus = true;//定义一个抽奖开关
            var timer = null;//定义时间标识符
			
			var photoId = [];
			var photoname = [];
			
			
			
			//显示图片
			window.onload = function(){

				let userName = localStorage.getItem("userAccount");
				var zhanghao =document.getElementById('zhanghao');
				zhanghao.innerHTML=(userName);
				axios({
					method: "get",
					url: "http://192.168.1.3:8080/user/select/userAccount?userAccount=" + userName,
					headers: {
					     'Access-Token': userName
					  }
				}).then(function(response) {
					let data = response.data.data;
					//console.log(response.data)
					//console.log(data)
					var li = document.getElementById("box").getElementsByTagName("ul");
					
					
					 for (var i = 0; i < data.length; i++) {
						let prize = data[i];
						var arr =[prize.prizeUrl]
						//console.log(arr)
						var a =prize.prizeId;
						photoId[i] = a;
						arr.forEach(function(item){
							var li = document.createElement('li');
							li.innerHTML = item;
							box.append(li);
							li.className='item';
							//console.log(li)
							var value = li.innerHTML;
							//console.log(value);
							
							axios({
								mathod: "get",
								url: "http://192.168.1.3:8080//media/download?fileName=" + value,
								responseType: 'blob',
								headers: {
								     'Access-Token': userName
								  }
							}).then(function(response) {
								var liimg = document.getElementById(value);
								li.innerHTML = "";
								var img = document.createElement("img");		
								const blob = new Blob([response.data], {
									type: response.data.type
								}); // 保存文件流为 Blob
								const imageUrl = (window.URL || window.webkitURL).createObjectURL(blob);
								img.src = imageUrl;
								li.appendChild(img);
							}).catch((error) => {
								
								console.log(error);
							})	
							
						})
						
					
						}
						
						//console.log(photoId[0])
						var startBtn = document.createElement('li');
						startBtn.innerHTML='开始抽奖';
						startBtn.className='ly';
						startBtn.id='lotteryBtn';
						startBtn.type='button';
						box.insertBefore(startBtn,box.children[4]);
						//var box =document.getElementById('box');
						document.getElementById('lotteryBtn').onclick = function(){
							
							cj();
						    if(lotteryStatus){
								
								//2、当抽奖开关为true的时候，可点击抽奖
								lotteryStatus = false;//抽奖开关设为false 处于抽奖中 即不能点击抽奖
								lotteryBtn.id = 'lotteryBtnStop';//更换抽奖按钮状态-禁止态
								time();
						    }else{
								alert("一天只能抽一次")
							}
						}
						
						 mistake();
						
					})
			}
			
			
			function mistake(){
				//console.log(photoId.length);
				if(photoId.length == 0){
					//var lotteryBox = document.getElementById('lotteryBox');
					//lotteryBox.innerHTML = "当前用户没有权限";
					//window.location="403.html"
				}else if(photoId.length>8){
					axios({
						method: "get",
						url: 'http://192.168.1.3:8080/error?msg=666666666666666666666666',
					}).then(function(response){
						alert("出错了")
						window.location="404.html"
					})
				}
			}
				
			
			//Math.round(Math.random() * 6000) + 1000)
			
			function time(){
				//3、定义重复性定时器，设置转动效果和速度
				timer = setInterval(function(){
				    lotteryLi[directionArray[lotteryIndex]].className = "item";
				    lotteryIndex++; //将物品连续在一起转动
				    if (lotteryIndex >= 8) {
				        lotteryIndex = 0;
				    }
				    lotteryLi[directionArray[lotteryIndex]].className = "item active"
				},100)
		
				
			}
			
			function time2(){
				
				
			timer = setInterval(function(){
			    lotteryLi[directionArray[lotteryIndex]].className = "item";
			    lotteryIndex++; //将物品连续在一起转动
			    if (lotteryIndex >= 8) {
			        lotteryIndex = 0;
			    }
			    lotteryLi[directionArray[lotteryIndex]].className = "item active"
			},100)
			
			setTimeout(function() {
			    clearInterval(timer);
			    lotteryStatus = false;
			    //document.getElementById('lotteryBtnStop').id = 'lotteryBtn'//更换抽奖按钮状态-激活态
				 document.getElementById('lotteryBtnStop').id = 'lotteryBtnStop'//更换抽奖按钮状态-激活态
				
			}, 1600)
			
			}
			
			function time3(){
			
				
			timer = setInterval(function(){
				
			    lotteryLi[directionArray[lotteryIndex]].className = "item";
			    lotteryIndex++; //将物品连续在一起转动
			    if (lotteryIndex >= 8) {
			        lotteryIndex = 0;
			    }
			    lotteryLi[directionArray[lotteryIndex]].className = "item active"
			},400)
				
				setTimeout(function() {
				    clearInterval(timer);
				    lotteryStatus = false;
				    //document.getElementById('lotteryBtnStop').id = 'lotteryBtn'//更换抽奖按钮状态-激活态
					 document.getElementById('lotteryBtnStop').id = 'lotteryBtnStop'//更换抽奖按钮状态-激活态
					
				}, 1200)
				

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
			
			function cj(){
				let userName = localStorage.getItem("userAccount");
				let pass= localStorage.getItem("Password");
				let num = localStorage.getItem("iphone");
				 //let Userid = localStorage.getItem("Id");
				
				let Data={
						 //userAccount:userName,
						 iphoneNum:num,
						 userId: 123,
				}
				
				//console.log(Data)
				axios({
					method: "post",
					url: "http://192.168.1.3:8080/user/luckdraw",
					data: Data,
					headers: {
					     'Access-Token': userName
					  }
				}).then(function(response) {
					let res = response.data.data;
					
				//console.log(res)
					
					/*
					                 九宫格位置
					                0    1    2
					    
					             7  3   按钮  4  3
					    
					                5    6    7  4
					                6    5               */
		
					if (response.data.code === 1) {
						//console.log(res)
						if(res.prizeId==photoId[0]){
						console.log(0)
						setTimeout(function() {
						    clearInterval(timer);
						    lotteryStatus = false;
						    //document.getElementById('lotteryBtnStop').id = 'lotteryBtn'//更换抽奖按钮状态-激活态
							 document.getElementById('lotteryBtnStop').id = 'lotteryBtnStop'//更换抽奖按钮状态-激活态
							  lotteryResult.innerText = '恭喜你中了' + res.prizeName
						}, 1600)
						
						}else if(res.prizeId==photoId[1]){
							console.log(1)
							setTimeout(function() {
							    clearInterval(timer);
							    lotteryStatus = false;
								 document.getElementById('lotteryBtnStop').id = 'lotteryBtnStop'//更换抽奖按钮状态-激活态
								  lotteryResult.innerText = '恭喜你中了' + res.prizeName
							}, 1700)
						}else if(res.prizeId==photoId[2]){
							console.log(2)
							setTimeout(function() {
							    clearInterval(timer);
							    lotteryStatus = false;
							    
								 document.getElementById('lotteryBtnStop').id = 'lotteryBtnStop'//更换抽奖按钮状态-激活态
								  lotteryResult.innerText = '恭喜你中了' + res.prizeName
							}, 1800)
						}else if(res.prizeId==photoId[3]){
							console.log(3)
							setTimeout(function() {
							    clearInterval(timer);
							    lotteryStatus = false;
								 document.getElementById('lotteryBtnStop').id = 'lotteryBtnStop'//更换抽奖按钮状态-激活态
								
								 lotteryResult.innerText = '恭喜你中了' + res.prizeName
							}, 2300)
						}else if(res.prizeId==photoId[4]){
							console.log(4)
							setTimeout(function() {
							    clearInterval(timer);
							    lotteryStatus = false;
								 document.getElementById('lotteryBtnStop').id = 'lotteryBtnStop'//更换抽奖按钮状态-激活态
								    lotteryResult.innerText = '恭喜你中了' + res.prizeName
							}, 1900)
						}else if(res.prizeId==photoId[5]){
							console.log(5)
							setTimeout(function() {
							    clearInterval(timer);
							    lotteryStatus = false;
								 document.getElementById('lotteryBtnStop').id = 'lotteryBtnStop'//更换抽奖按钮状态-激活态
								 lotteryResult.innerText = '恭喜你中了' + res.prizeName
							}, 2200)
						}else if(res.prizeId==photoId[6]){
							console.log(6)
							setTimeout(function() {
							    clearInterval(timer);
							    lotteryStatus = false;
							
								 document.getElementById('lotteryBtnStop').id = 'lotteryBtnStop'//更换抽奖按钮状态-激活态
								 lotteryResult.innerText = '恭喜你中了' + res.prizeName
							}, 2100)
						}else if(res.prizeId==photoId[7]){
							console.log(7)
							setTimeout(function() {
							    clearInterval(timer);
							    lotteryStatus = false;
								 document.getElementById('lotteryBtnStop').id = 'lotteryBtnStop'//更换抽奖按钮状态-激活态
								 lotteryResult.innerText = '恭喜你中了' + res.prizeName
							}, 2000)
						}
				
					} else {
					 alert(res.msg)
					}
				})
			}
			
			
		