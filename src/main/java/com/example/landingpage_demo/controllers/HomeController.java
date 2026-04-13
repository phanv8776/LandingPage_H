package com.example.landingpage_demo.controllers;

import com.example.landingpage_demo.Service.ProductService;
import com.example.landingpage_demo.Service.SupportRequestService;
import com.example.landingpage_demo.dto.ProductDTO;
import com.example.landingpage_demo.dto.SupportRequestDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
public class HomeController {
//
//    @GetMapping("/")
//    public String index(){
//    return "Layout/demo";
//    }

    @Autowired
    private ProductService productService;
    @Autowired
    private SupportRequestService supportService;

        @GetMapping("/")
        public String index(Model model){

                // Lấy 5 sản phẩm mới nhất để hiển thị vào 5 ô đó
                Page<ProductDTO> products = productService.getAll(0, 3);

                // Đẩy danh sách vào model với tên là "listProduct"
                model.addAttribute("listProduct", products.getContent());

            return "Home/Layout/demo";
        }

    @GetMapping("/search")
    public String search(@RequestParam("keyword") String keyword,
                         @RequestParam(defaultValue = "0") int page,
                         Model model) {

        // Gọi service tìm kiếm
        Page<ProductDTO> searchResult = productService.searchJob(keyword, page, 3);

        // Gửi kết quả về lại trang index (hoặc trang search riêng)
        model.addAttribute("listProduct", searchResult.getContent());
        model.addAttribute("keyword", keyword); // Để hiển thị lại từ khóa đã tìm
        if(keyword == null){
            return "redirect:/";
        }

        return "Home/Layout/demo";
    }
    @GetMapping("/api/suggestions")
    @ResponseBody
    public List<ProductDTO> getSuggestions(@RequestParam("keyword") String keyword) {
        // Chỉ lấy 5 sản phẩm gợi ý để nhanh
        return productService.searchJob(keyword, 0, 3).getContent();
    }



    @PostMapping("/support/submit")
    public String submit(@Validated @ModelAttribute("dto") SupportRequestDTO supportDTO, BindingResult result, Model model, RedirectAttributes ra) {
        supportService.sendSupportRequest(supportDTO);
        ra.addFlashAttribute("message", "Gửi thành công!");
        return "redirect:/";
    }
}

