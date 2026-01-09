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


### 把Consul作为配置中心使用

- 客户端引入 pom.xml

```xml
<!-- Consul 配置中心 -->
<dependency>
    <groupId>org.springframework.cloud</groupId>
    <artifactId>spring-cloud-starter-consul-config</artifactId>
</dependency>
```

- 客户端配置 application.yml

```yml
spring:
  config:
    # 关键点：Consul 配置中心必须用 ConfigData import 语法
    import: "optional:consul:127.0.0.1:8500"
  application:
    name: svc-a
  cloud:
    consul:
      host: 127.0.0.1
      port: 8500
      config:
        format: YAML
        data-key: data
      discovery:
        prefer-ip-address: true
        health-check-path: /actuator/health
        health-check-interval: 5s
        deregister: true
```

- conosul Key/Value 路径 /config/svc-a/data

```yml
server:
  port: 9800
```

- 手动拉取配置测试

```shell
curl -i "http://127.0.0.1:8500/v1/kv/config/svc-a/data?raw"
HTTP/1.1 200 OK
Content-Length: 21
Content-Security-Policy: sandbox
Content-Type: text/plain
Vary: Accept-Encoding
X-Consul-Default-Acl-Policy: allow
X-Consul-Index: 118
X-Consul-Knownleader: true
X-Consul-Lastcontact: 0
X-Consul-Query-Backend: blocking-query
X-Content-Type-Options: nosniff
Date: Fri, 09 Jan 2026 12:34:26 GMT

server:
  port: 9800
```

- consule配置手动导出

```shell
docker exec -it consul sh

consul kv export config/svc-a/ > svc-a_config.json

cat svc-a_config.json
[
	{
		"key": "config/svc-a/data",
		"flags": 0,
		"value": "c2VydmVyOgogIHBvcnQ6IDk4MDAK"
	}
]

# base64 解码
echo "c2VydmVyOgogIHBvcnQ6IDk4MDAK" | base64 --decode
```