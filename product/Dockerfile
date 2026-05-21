FROM eclipse-temurin:17-jdk-alpine
# اضافه کردن یک کاربر غیر ریشه برای امنیت بیشتر
RUN addgroup -S spring && adduser -S spring -G spring
USER spring:spring

WORKDIR /app
# آرگومان برای دریافت نام فایل JAR (اختیاری برای انعطاف بیشتر)
ARG JAR_FILE=target/*.jar
COPY ${JAR_FILE} app.jar

# بهینه‌سازی برای لایه‌های داکر
ENTRYPOINT ["java", "-Djava.security.egd=file:/dev/./urandom", "-jar", "app.jar"]
