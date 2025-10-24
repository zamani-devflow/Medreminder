import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { MatCardModule } from '@angular/material/card';

@Component({
  selector: 'app-impressum',
  standalone: true,
  imports: [CommonModule, MatCardModule],
  templateUrl: './impressum.html',
  styleUrls: ['./impressum.scss']
})
export class ImpressumComponent {}
