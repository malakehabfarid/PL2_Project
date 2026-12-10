package com.pharmacy.service;

import com.pharmacy.file.JsonFileManager;
import com.pharmacy.model.Medicine;
import java.util.List;

public class MedicineService {

    public List<Medicine> getAllMedicines() {
        return JsonFileManager.readFromFile(DataPaths.MEDICINES, Medicine[].class);
    }

    public void saveAll(List<Medicine> list) {
        JsonFileManager.writeToFile(DataPaths.MEDICINES, list);
    }

    public Medicine findById(int id) {
        return getAllMedicines().stream().filter(m -> m.getId() == id).findFirst().orElse(null);
    }

    public void addMedicine(Medicine m) {
        List<Medicine> list = getAllMedicines();
        if (list.stream().anyMatch(x -> x.getCode().equalsIgnoreCase(m.getCode()))) {
            throw new IllegalArgumentException("Medicine code already exists.");
        }
        if (m.getId() <= 0) {
            m.setId(list.stream().mapToInt(Medicine::getId).max().orElse(100) + 1);
        }
        list.add(m);
        saveAll(list);
    }

    public void updateMedicine(Medicine m) {
        List<Medicine> list = getAllMedicines();
        boolean found = false;
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).getId() == m.getId()) {
                list.set(i, m);
                found = true;
                break;
            }
        }
        if (!found) {
            throw new IllegalArgumentException("Medicine not found.");
        }
        saveAll(list);
    }

    public void deleteMedicine(int id) {
        List<Medicine> list = getAllMedicines();
        if (list.removeIf(m -> m.getId() == id)) {
            saveAll(list);
        } else {
            throw new IllegalArgumentException("Medicine not found.");
        }
    }

    public List<Medicine> search(String keyword) {
        String k = keyword.toLowerCase();
        return getAllMedicines().stream().filter(m -> m.getName().toLowerCase().contains(k) || m.getCode().toLowerCase().contains(k)).toList();
    }
}
