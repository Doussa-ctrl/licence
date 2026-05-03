package memoire.licence.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import jakarta.servlet.http.HttpSession;

import memoire.licence.Service.ProfileService;
import memoire.licence.model.User;

@Controller
@RequestMapping("/profile")
public class ProfileController {
@Autowired
private ProfileService profileService;
    @GetMapping
    public String profile(HttpSession session, Model model) {

        User user = (User) session.getAttribute("user");
  if (user == null || !"Customer".equals(user.getRole())) {
            session.setAttribute("redirectAfterLogin", "/profile");
            return "redirect:/logincustomer";
        }
        model.addAttribute("user", user);

        return "profile";
    }
  @PostMapping("/upload")
    public String uploadImage(@RequestParam("file") MultipartFile file,
                              HttpSession session) throws Exception {

         User user = (User) session.getAttribute("user");

        if (file.isEmpty()) {
            return "redirect:/profile?error=empty";
        }

        String imageUrl = profileService.uploadImage(file);

        profileService.updateUserImage(user, imageUrl);

        session.setAttribute("user", user);

        return "redirect:/profile";
    }
@PostMapping("/change-password")
public String changePassword(@RequestParam String oldPassword,
                             @RequestParam String newPassword,
                             HttpSession session) {

    User user = (User) session.getAttribute("user");

    boolean success = profileService.changePassword(user, oldPassword, newPassword);

    if (!success) {
        return "redirect:/profile?error=wrong_password";
    }

    session.setAttribute("user", user);

    return "redirect:/profile?success=password_changed";
}}