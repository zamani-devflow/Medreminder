import { Injectable } from '@angular/core';
import { HttpClient, HttpHeaders } from '@angular/common/http';
import { Observable } from 'rxjs';


@Injectable({
  providedIn: 'root'
})
export class ProtokollService {
  constructor(private readonly http: HttpClient) {}

  exportProtokollCsv(): Observable<Blob> {
    const headers = new HttpHeaders({
      Authorization: 'Basic ' + btoa('user:ChangeMe123!')
    });

    return this.http.get('http://localhost:8080/api/protokoll/export', {
      headers,
      responseType: 'blob'
    });
  }
}
