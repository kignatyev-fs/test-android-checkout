FS Checkout tester from Android APP
---
set shell with credentials to connect to BrowserStack

```shell
export BROWSERSTACK_USERNAME="xxxx"
export BROWSERSTACK_ACCESS_KEY="zzzz"
```


Run tests
---

```shell
#upload test sites to S3
./push-test-sites-to-s3.sh

#run tests
mvn -P browserstack  clean test
#debug tests
mvn -P browserstack -Dmaven.surefire.debug clean test
```