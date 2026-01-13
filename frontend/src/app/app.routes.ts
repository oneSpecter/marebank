import { Routes } from '@angular/router';
import { LoginComponent } from './components/login/login.component';
import { RegisterComponent } from './components/register/register.component';
import { HomeComponent } from './components/home/home.component';
import { AuthGuard } from './guards/auth/auth.guard';
import { AdminAreaComponent } from './components/admin/admin-area/admin-area.component';
import { AdminGuard } from './guards/admin/admin.guard';
import { CartaComponent } from './components/carta/carta.component';
import { CreaCartaComponent } from './components/crea-carta/crea-carta.component';
import { InfoComponent } from './components/info/info.component';
import { GestioneCarteComponent } from './components/gestione-carte/gestione-carte.component';
import { MovimentiComponent } from './components/movimenti/movimenti.component';
import { UtentiAdminComponent } from './components/admin/utenti-admin/utenti-admin.component';
import { TransazioniAdminComponent } from './components/admin/transazioni-admin/transazioni-admin.component';
import { CarteAdminComponent } from './components/admin/carte-admin/carte-admin.component';
import { TipologieAdminComponent } from './components/admin/tipologie-admin/tipologie-admin.component';
import { CreaAdminComponent } from './components/admin/crea-admin/crea-admin.component';
import { ShopComponent } from './components/shop/shop.component';
import { GestioneAdminComponent } from './components/admin/gestione-admin/gestione-admin.component';

export const routes: Routes = [
  { path: '', redirectTo: 'login', pathMatch: 'full'},
  { path: 'login', component: LoginComponent},
  { path: 'register', component: RegisterComponent},
  { path: 'home', component: HomeComponent, canActivate: [AuthGuard]},
  { path: 'carta/:id', component: CartaComponent, canActivate: [AuthGuard]},
  { path: 'crea-carta', component: CreaCartaComponent, canActivate: [AuthGuard]},
  { path: 'info', component: InfoComponent, canActivate: [AuthGuard]},
  { path: 'gestione-carte', component: GestioneCarteComponent, canActivate: [AuthGuard]},
  { path: 'movimenti', component: MovimentiComponent, canActivate: [AuthGuard]},
  { path: 'shop', component: ShopComponent, canActivate: [AuthGuard]},

  //admin area
  { path: 'admin-area', component: AdminAreaComponent, canActivate: [AdminGuard]},
  { path: 'admin-area/crea-admin', component: CreaAdminComponent, canActivate: [AdminGuard]},
  { path: 'admin-area/gestione-admin', component: GestioneAdminComponent, canActivate: [AdminGuard]},
  { path: 'admin-area/utenti', component: UtentiAdminComponent, canActivate: [AdminGuard] },
  { path: 'admin-area/transazioni', component: TransazioniAdminComponent, canActivate: [AdminGuard] },
  { path: 'admin-area/carte', component: CarteAdminComponent, canActivate: [AdminGuard] },
  { path: 'admin-area/tipologie', component: TipologieAdminComponent, canActivate: [AdminGuard] },
];

