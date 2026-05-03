package memoire.licence.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;


import memoire.licence.Repository.UserRepository;
import memoire.licence.model.User;

@Service
public class ProfileService {

    @Autowired
    private UserRepository userRepository;

   

    // رفع الصورة
    public String uploadImage(MultipartFile file) throws Exception {

        String fileName = System.currentTimeMillis() + "_" + file.getOriginalFilename();

        String uploadDir = System.getProperty("user.dir") + "/images/profiles/";

        java.io.File dir = new java.io.File(uploadDir);
        if (!dir.exists()) {
            dir.mkdirs();
        }

        file.transferTo(new java.io.File(uploadDir + fileName));

        return "/images/profiles/" + fileName;
    }

    // تحديث صورة المستخدم
    public void updateUserImage(User user, String imageUrl) {
        user.setImageUrl(imageUrl);
        userRepository.save(user);
    }
    @Autowired
private PasswordEncoder passwordEncoder;

public boolean changePassword(User user, String oldPassword, String newPassword) {

    if (user == null) return false;

    // التحقق من كلمة السر المشفرة
    if (!passwordEncoder.matches(oldPassword, user.getPassword())) {
        return false;
    }

    // تشفير كلمة السر الجديدة
    String encodedPassword = passwordEncoder.encode(newPassword);

    user.setPassword(encodedPassword);

    userRepository.save(user);

    return true;
}
}