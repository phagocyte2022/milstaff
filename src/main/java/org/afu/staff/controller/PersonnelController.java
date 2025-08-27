package org.afu.staff.controller;

import org.afu.staff.Service.PersonnelService;
import org.afu.staff.model.Personnel;
import org.springframework.beans.factory.annotation.Autowired;
import org.zkoss.bind.annotation.Command;
import org.zkoss.bind.annotation.NotifyChange;
import org.zkoss.bind.annotation.*;


import java.util.List;

public class PersonnelController {

    @Autowired
    private PersonnelService personnelService;

    private Personnel personnel = new Personnel();
    private List<Personnel> personnelList;

    @Command
    @NotifyChange("personnelList")
    public void loadPersonnel() {
        personnelList = personnelService.findAll();
    }


}
