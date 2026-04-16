package com.example.student.controller.base;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import jakarta.validation.Valid;

@RequiredArgsConstructor
@SessionAttributes("currentPage")
public abstract class BaseViewController<T> {

    protected abstract Page<T> getAll(int page, int size);
    protected abstract T getById(Long id);
    protected abstract void create(T dto);
    protected abstract void update(Long id, T dto);
    protected abstract void delete(Long id);

    protected abstract String getListViewPath();
    protected abstract String getAddViewPath();
    protected abstract String getEditViewPath();
    protected abstract String getTableFragmentPath();
    protected abstract String getEntityName();

    @GetMapping("/fragment")
    public String getTableFragment(Model model, @RequestParam(defaultValue = "0") int page) {
        loadEntities(model, page, 5);
        return getTableFragmentPath();
    }

    protected void loadEntities(Model model, int page, int size) {
        Page<T> entityPage = getAll(page, size);
        model.addAttribute(getEntityName() + "s", entityPage.getContent());
        model.addAttribute("totalPages", entityPage.getTotalPages());
        model.addAttribute("currentPage", page);
    }

    @GetMapping("/list")
    public String showList(Model model) {
        loadEntities(model, 0, 5);
        model.addAttribute("activeTab", getEntityName() + "s");
        return getListViewPath();
    }

    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute(getEntityName(), createNewInstance());
        model.addAttribute("activeTab", getEntityName() + "s");
        return getAddViewPath();
    }

    @PostMapping("/create")
    public String createEntity(@Valid @ModelAttribute(binding = true) T dto,
                               BindingResult result,
                               Model model) {
        if (result.hasErrors()) {
            model.addAttribute("activeTab", getEntityName() + "s");
            return getAddViewPath();
        }

        try {
            create(dto);
            return "redirect:/" + getEntityName() + "s/list";
        } catch (Exception e) {
            model.addAttribute("errorMessage", e.getMessage());
            model.addAttribute("activeTab", getEntityName() + "s");
            return getAddViewPath();
        }
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        model.addAttribute(getEntityName(), getById(id));
        model.addAttribute("activeTab", getEntityName() + "s");
        return getEditViewPath();
    }

    @PostMapping("/update")
    public String updateEntity(@Valid @ModelAttribute(binding = true) T dto,
                               BindingResult result,
                               Model model) {
        if (result.hasErrors()) {
            model.addAttribute("activeTab", getEntityName() + "s");
            return getEditViewPath();
        }

        try {
            update(getId(dto), dto);
            return "redirect:/" + getEntityName() + "s/list";
        } catch (Exception e) {
            model.addAttribute("errorMessage", e.getMessage());
            model.addAttribute("activeTab", getEntityName() + "s");
            return getEditViewPath();
        }
    }

    @GetMapping("/delete/{id}")
    public String deleteEntity(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        try {
            delete(id);
            redirectAttributes.addFlashAttribute("successMessage",
                    getEntityName().substring(0, 1).toUpperCase() +
                            getEntityName().substring(1) + " deleted successfully!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", e.getMessage());
        }
        return "redirect:/" + getEntityName() + "s/list";
    }

    protected abstract T createNewInstance();
    protected abstract Long getId(T dto);
}