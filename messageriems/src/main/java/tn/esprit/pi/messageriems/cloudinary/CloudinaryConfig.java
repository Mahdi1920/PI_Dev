package tn.esprit.pi.messageriems.cloudinary;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import com.cloudinary.Cloudinary;
import com.cloudinary.utils.ObjectUtils;

@Configuration
public class CloudinaryConfig {

    @Bean
    public Cloudinary cloudinary() {
        return new Cloudinary(ObjectUtils.asMap(
                "cloud_name", "dws22n8lw",
                "api_key", "419554578771718",
                "api_secret", "p4NXdrske0FcwTjmGNPRQJ27x6U"
        ));
    }
}
