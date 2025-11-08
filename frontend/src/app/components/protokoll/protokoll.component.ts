import { Component } from '@angular/core';
import { ProtokollService } from '../../services/protokoll.service';
import { CommonModule } from '@angular/common';

@Component({
  selector: 'app-protokoll',
  standalone: true,
  templateUrl: './protokoll.component.html',
    styleUrls: ['./protokoll.component.scss'],
   imports: [CommonModule]
})
export class ProtokollComponent {

  constructor(private readonly protokollService: ProtokollService) {}

  downloadCsv() {
    this.protokollService.exportProtokollCsv().subscribe(blob => {
      const url = window.URL.createObjectURL(blob);
      const a = document.createElement('a');
      a.href = url;
      a.download = 'protokoll_export.csv';
      a.click();
      window.URL.revokeObjectURL(url);
    });
  }
}
