package springboot.exercise.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import springboot.exercise.model.entity.Medicine;
import springboot.exercise.repository.MedicineRepository;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/medicines")
public class MedicineController {

    @Autowired
    private MedicineRepository medicineRepository;

    // API để lấy danh sách thuốc đã hết hạn so với ngày hiện tại
    @GetMapping("/expired")
    public List<Medicine> getExpiredMedicines() {
        LocalDate currentDate = LocalDate.now();
        return medicineRepository.findExpiredMedicines(currentDate);
    }
}
