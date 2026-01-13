import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { CreaTransazioneDTO } from '../../models/crea-trans.dto';

@Injectable({
  providedIn: 'root'
})
export class ShopService {

  private api = 'http://localhost:8080/api/trans/post/create';

  constructor(private http: HttpClient) {}

  transazione(dto: CreaTransazioneDTO) {
     console.log('DTO al backend:', dto);
    return this.http.post<CreaTransazioneDTO>(this.api,
      dto,
      { withCredentials: true }
    );
  }
}
