package re.ss9.bai4.phan3;

@Controller
@RequestMapping("/register")
@SessionAttributes("sellerForm")
public class SellerController {

    // Khởi tạo object ban đầu
    @ModelAttribute("sellerForm")
    public SellerForm initForm() {
        return new SellerForm();
    }

    // ===== STEP 1 =====
    @GetMapping("/step-1")
    public String step1() {
        return "step1";
    }

    @PostMapping("/step-1")
    public String handleStep1(@ModelAttribute("sellerForm") SellerForm form) {
        return "redirect:/register/step-2";
    }

    // ===== STEP 2 =====
    @GetMapping("/step-2")
    public String step2() {
        return "step2";
    }

    @PostMapping("/step-2")
    public String handleStep2(@ModelAttribute("sellerForm") SellerForm form) {
        return "redirect:/register/step-3";
    }

    // ===== STEP 3 =====
    @GetMapping("/step-3")
    public String step3() {
        return "step3";
    }

    @PostMapping("/finish")
    public String finish(@ModelAttribute("sellerForm") SellerForm form,
                         SessionStatus status) {

        // TODO: lưu DB
        System.out.println("Saving: " + form.getFullName());

        // DỌN SESSION (CỰC QUAN TRỌNG)
        status.setComplete();

        return "redirect:/success";
    }
}