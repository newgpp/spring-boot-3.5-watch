### consul docker启动

```shell

docker run -d --name consul -p 8500:8500 -p 8600:8600/udp hashicorp/consul:1.17 agent -server -bootstrap-expect=1 -ui -client 0.0.0.0


```



### 测试实例下线场景

- 打开注册中心控制台 http://localhost:8500/ui/dc1/services
- 启动 gw
- 启动 svc-a 
- 打包 svc-b
- java -jar svc-b-1.0.0-SNAPSHOT.jar --server.port=9010
- java -jar svc-b-1.0.0-SNAPSHOT.jar --server.port=9012
- 不断请求 http://127.0.0.1:8080/svc-a/call-b
- 下线一台 svc-b
- 查看请求报错情况
