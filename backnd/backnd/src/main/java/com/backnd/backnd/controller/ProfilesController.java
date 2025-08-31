//package com.backnd.backnd.controller;
//
//import org.springframework.web.bind.annotation.*;
//import com.backnd.backnd.dto.RuleStrengthDto;
//import com.backnd.backnd.entity.PSX_PROFILES;
//import com.backnd.backnd.repository.PSXProfilesRepository;
//
//import java.util.ArrayList;
//import java.util.List;
//
//@RestController
//@CrossOrigin(origins = "http://localhost:4200")
//@RequestMapping("/api/profiles")
//public class ProfilesController {
//
//    private final PSXProfilesRepository repository;
//
//    public ProfilesController(PSXProfilesRepository repository) {
//        this.repository = repository;
//    }
//
//    // ✅ Update multiple rules or save newly selected rules
//    @PostMapping("/update-rules")
//    public List<PSX_PROFILES> updateMultipleProfiles(@RequestBody List<RuleStrengthDto> rules) {
//        List<PSX_PROFILES> updatedProfiles = new ArrayList<>();
//
//        for (RuleStrengthDto ruleDto : rules) {
//            // Fetch all profiles for this ruleNumber
//            List<PSX_PROFILES> profiles = repository.findByRuleNumber(ruleDto.getRuleNumber());
//
//            for (PSX_PROFILES profile : profiles) {
//                String oldScale = profile.getScale_stringet_csv();
//                if (oldScale != null && !oldScale.isEmpty()) {
//                    // Replace the strength value in the CSV for this profile
//                    String updatedScale = oldScale.replaceAll(">=,\\d+;", ">=," + ruleDto.getStrength() + ";");
//                    profile.setScale_stringet_csv(updatedScale);
//                    repository.save(profile);
//                    updatedProfiles.add(profile);
//                }
//            }
//        }
//
//        return updatedProfiles;
//    }
//}

package com.backnd.backnd.controller;

import org.springframework.web.bind.annotation.*;
import com.backnd.backnd.dto.RuleStrengthDto;
import com.backnd.backnd.entity.PSX_PROFILES;
import com.backnd.backnd.repository.PSXProfilesRepository;

import java.util.ArrayList;
import java.util.List;

@RestController
@CrossOrigin(origins = "http://localhost:4200") // Allows Angular frontend
@RequestMapping("/api/profiles")
public class ProfilesController {

    private final PSXProfilesRepository repository;

    public ProfilesController(PSXProfilesRepository repository) {
        this.repository = repository;
    }

    // Update multiple profiles with selected strengths
    @PostMapping("/update-rules")
    public List<PSX_PROFILES> updateMultipleProfiles(@RequestBody List<RuleStrengthDto> rules) {
        List<PSX_PROFILES> updatedProfiles = new ArrayList<>();

        for (RuleStrengthDto ruleDto : rules) {
            if (ruleDto.getProfileId() == null) continue;

            PSX_PROFILES profile = repository.findById(ruleDto.getProfileId()).orElse(null);
            if (profile != null) {
                String oldScale = profile.getScale_stringet_csv();
                if (oldScale != null && !oldScale.isEmpty()) {
                    // Replace strength with the new value
                    String updatedScale = oldScale.replaceAll(">=,\\d+;", ">=," + ruleDto.getStrength() + ";");
                    profile.setScale_stringet_csv(updatedScale);
                    repository.save(profile);
                    updatedProfiles.add(profile);
                }
            }
        }

        return updatedProfiles;
    }
}
