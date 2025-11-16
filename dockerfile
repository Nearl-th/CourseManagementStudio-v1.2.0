# ========= 构建阶段 =========
FROM maven:3.9-openjdk-17 AS build

WORKDIR /app

# 先拷贝 pom.xml，预热依赖缓存
COPY pom.xml .
RUN mvn -B dependency:go-offline

# 再拷贝源码
COPY src ./src

# 打包（跳过测试，避免环境问题）
RUN mvn clean package -DskipTests

# ========= 运行阶段 =========
FROM openjdk:17-slim

# 可选：创建非 root 用户（加分项）
RUN useradd -m appuser

WORKDIR /app

# 拷贝构建好的 jar，自动匹配 target 下的 jar 文件
COPY --from=build /app/target/*.jar app.jar

EXPOSE 8080

# 可选：用非 root 用户运行
USER appuser

ENTRYPOINT ["java", "-jar", "app.jar"]
