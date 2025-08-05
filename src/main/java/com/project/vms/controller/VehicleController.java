package com.project.vms.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.project.vms.model.Vehicle;
import com.project.vms.service.VehicleService;


@Controller
public class VehicleController {

    @Autowired
    private VehicleService vehicleService;

    // 🏠 GET: Home page with vehicle list
    @RequestMapping(value = "/")
    public String showHomePage(Model model) {
        model.addAttribute("vehicleList", vehicleService.getVehicles());
        return "index"; // index.jsp
    }

    // 📝 GET: Show registration form
    @RequestMapping(value = "/register", method = RequestMethod.GET)
    public String showRegisterPage(Model model) {
        model.addAttribute("vehicle", new Vehicle());
        System.out.println("✔ Registration page opened");
        return "register"; // register.jsp
    }

    // 💾 POST: Save new vehicle
    @RequestMapping(value = "/register", method = RequestMethod.POST)
    public String registerVehicle(@ModelAttribute Vehicle vehicle, Model model) {
        System.out.println("✔ Registering vehicle: " + vehicle);
        vehicleService.saveVehicle(vehicle);
        model.addAttribute("vehicleList", vehicleService.getVehicles());
        return "index"; // index.jsp
    }

    // 🔓 GET: Show login form
    @RequestMapping(value = "/login", method = RequestMethod.GET)
    public String showLoginPage() {
        System.out.println("✔ Login page opened");
        return "login"; // login.jsp
    }

    // 🔐 POST: Handle login validation
    @RequestMapping(value = "/login", method = RequestMethod.POST)
    public String loginUser(@RequestParam String username,
                            @RequestParam String password,
                            Model model) {
        System.out.println("✔ Login attempt by: " + username);

        if (username.equalsIgnoreCase(com.project.vms.constants.UserCredentials.USERNAME) &&
            password.equals(com.project.vms.constants.UserCredentials.PASSWORD)) {

            model.addAttribute("vehicleList", vehicleService.getVehicles());
            return "success"; // success.jsp
        }

        model.addAttribute("error", "Invalid username or password");
        return "index"; // fallback
    }

    // ✏️ GET: Edit vehicle form
    @RequestMapping(value = "/edit/{vehicleId}")
    public String showUpdateForm(@PathVariable int vehicleId, Model model) {
        Vehicle v = vehicleService.getVehicle((long) vehicleId);
        model.addAttribute("vehicle", v);
        return "updateVehicle"; // updateVehicle.jsp
    }

    // 🛠️ POST: Update vehicle
    @RequestMapping(value = "/update", method = RequestMethod.POST)
    public String updateVehicle(@ModelAttribute Vehicle vehicle) {
        vehicleService.saveVehicle(vehicle); // handles both save & update
        return "redirect:/";
    }

    // ❌ DELETE: Delete vehicle
    @RequestMapping(value = "/delete/{vehicleId}")
    public String deleteVehicle(@PathVariable int vehicleId) {
        vehicleService.deleteVehicle((long) vehicleId);
        return "redirect:/";
    }
}
