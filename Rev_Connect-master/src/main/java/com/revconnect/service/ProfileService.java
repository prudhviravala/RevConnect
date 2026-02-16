package com.revconnect.service;

import com.revconnect.dao.ProfileDAO;
import com.revconnect.model.Profile;

public class ProfileService {
    private final ProfileDAO profileDAO = new ProfileDAO();

    public boolean createProfile(Profile p) {
        return profileDAO.create(p);
    }

    public String viewProfile(int userId) {
        Profile p = profileDAO.findByUserId(userId);
        if (p == null) return "❌ Profile not found";

        StringBuilder sb = new StringBuilder();

        sb.append("\n👤 PROFILE DETAILS\n");
        sb.append("=".repeat(50)).append("\n");
        sb.append("Name      : ").append(p.getFullName()).append("\n");
        sb.append("Bio       : ").append(p.getBio()).append("\n");
        sb.append("Location  : ").append(p.getLocation()).append("\n");
        sb.append("Website   : ").append(p.getWebsite()).append("\n");

        if (p.getCategory() != null) {
            sb.append("Category  : ").append(p.getCategory()).append("\n");
        }

        if (p.getContactInfo() != null) {
            sb.append("Contact   : ").append(p.getContactInfo()).append("\n");
        }

        // ✅ ADDED: Show business address
        if (p.getBusinessAddress() != null && !p.getBusinessAddress().isBlank()) {
            sb.append("Address   : ").append(p.getBusinessAddress()).append("\n");
        }

        // ✅ ADDED: Show business hours (THE FIX!)
        if (p.getBusinessHours() != null && !p.getBusinessHours().isBlank()) {
            sb.append("\n🕒 BUSINESS HOURS\n");
            sb.append("-".repeat(30)).append("\n");
            String formattedHours = formatBusinessHours(p.getBusinessHours());
            sb.append(formattedHours).append("\n");
        }

        // ✅ Already in your code
        if (p.getExternalLinks() != null && !p.getExternalLinks().isBlank()) {
            sb.append("\n🔗 External Links:\n");
            sb.append(p.getExternalLinks()).append("\n");
        }

        return sb.toString();
    }

    // ✅ NEW HELPER METHOD: Format business hours with line breaks
    private String formatBusinessHours(String hours) {
        if (hours == null || hours.isBlank()) {
            return "Not specified";
        }

        // Replace common patterns with line breaks
        String formatted = hours
                .replace(" MON ", "\nMON ")
                .replace(" TUE ", "\nTUE ")
                .replace(" WED ", "\nWED ")
                .replace(" THU ", "\nTHU ")
                .replace(" FRI ", "\nFRI ")
                .replace(" SAT ", "\nSAT ")
                .replace(" SUN ", "\nSUN ")
                .replace(" : ", ": ")
                .replace(" - ", " - ");

        return formatted;
    }

    public boolean updateProfile(Profile p) {
        return profileDAO.update(p);
    }

    public boolean updatePrivacy(int userId, String visibility) {
        return profileDAO.updatePrivacy(userId, visibility);
    }

    public String viewBusinessHours(int userId) {
        String hours = profileDAO.getBusinessHours(userId);

        if (hours == null || hours.isBlank()) {
            return "📭 Business hours not set";
        }

        // Use the same formatter
        return "\n🕒 BUSINESS HOURS\n" + formatBusinessHours(hours);
    }

    public boolean updateBusinessHours(int userId, String hours) {
        return profileDAO.updateBusinessHours(userId, hours);
    }

    public boolean updateExternalLinks(int userId, String links) {
        int profileId = profileDAO.getProfileIdByUserId(userId);
        if (profileId == -1) return false;

        return profileDAO.updateExternalLinks(profileId, links);
    }

    public Profile getProfileByUserId(int userId) {
        return profileDAO.findByUserId(userId);
    }
}