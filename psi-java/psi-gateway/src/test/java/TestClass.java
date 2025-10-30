import com.zeroone.star.gateway.GatewayApplication;
import com.zeroone.star.project.constant.RedisConstant;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.redis.core.RedisTemplate;

import javax.annotation.Resource;



@SpringBootTest(classes = GatewayApplication.class)
public class TestClass {

    @Resource
    private RedisTemplate<String, Object> redisTemplate;
    
    // TODO: 添加测试方法
    // 示例测试方法结构：
     @Test
     public void testSomething() {
         String token = "eyJhbGciOiJSUzI1NiIsInR5cCI6IkpXVCJ9.eyJmcmFtZU5hbWUiOiLpu5jorqTnu4Tnu4ciLCJ1c2VyX25hbWUiOiJhZG1pbiIsImZyYW1lSWQiOiIwIiwic2NvcGUiOlsiYWxsIl0sImlkIjoyLCJleHAiOjE3NjE5MTgzODIsImF1dGhvcml0aWVzIjpbIua1i-ivleinkuiJsiJdLCJqdGkiOiI4NzAxNGY0Ny01ZTRkLTQ0NzgtOWFjMy1jZjNiMjg1NWY0MGQiLCJjbGllbnRfaWQiOiJwc2ktbWFuYWdlciJ9.LBdcnJqkJOS6nVSqnCCbTP_xz02uDTLy-2O9twILYw1X3Ug39iIxXWnTNTm9-1UJp6QDOH5z-2_4YpYNJHEfZ6HTtxo_awM7TfoOoSI3u51TdwMriOk11O1E9JxwU3sF7Pj-8MkB0iy9dnQ_CNRqDcgldkBSP6ySka-EhY6oDfp4d9eLsI7KKD06nHE_rfe4sl3dsi-4IZWcNe5rAkV9V4lmMDZRbnZHGp4FhH9N6Z9CT6PVCQwIt3Mf5DuXAgahAq50TqI-s2QJ5-W2i749FCJurM7DC6BgNEbp8I85Vc5OvKe45KhJH3HPbk3WyN_OhlDNkh_kQh8mf71tvoXp7A";
//         redisTemplate.opsForValue().set(RedisConstant.LOGOUT_TOKEN_PREFIX + token, RedisConstant.TOKEN_STATUS_ACTIVE);
         String s = (String)redisTemplate.opsForValue().get(
                 RedisConstant.LOGOUT_TOKEN_PREFIX + token);
         System.out.println(s);

     }
    
}
