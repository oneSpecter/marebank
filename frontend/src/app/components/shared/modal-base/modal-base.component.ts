import { ChangeDetectionStrategy, Component, EventEmitter, Input, Output } from '@angular/core';
import { CommonModule } from '@angular/common';
import { DialogModule } from 'primeng/dialog';
import { ButtonModule } from 'primeng/button';

type ModalType = 'info' | 'confirm';

@Component({
  selector: 'app-modal-base',
  standalone: true,
  imports: [CommonModule, DialogModule, ButtonModule],
  templateUrl: './modal-base.component.html',
  styleUrls: ['./modal-base.component.css'],
  changeDetection: ChangeDetectionStrategy.OnPush
})

export class ModalBaseComponent {
  @Input() visible = false;
  @Output() visibleChange = new EventEmitter<boolean>();

  @Input() header = 'Avviso';
  @Input() message = '';
  @Input() type: ModalType = 'info';
  @Input() width = '24rem';
  @Input() confirmLabel = 'Conferma';
  @Input() cancelLabel = 'Annulla';
  @Input() closeLabel = 'Chiudi';

  @Output() confirm = new EventEmitter<void>();
  @Output() cancel = new EventEmitter<void>();
  @Output() closed = new EventEmitter<void>();

  private userAction: 'confirm' | 'cancel' | null = null;

  private emitVisible(value: boolean) {
    this.visible = value;
    this.visibleChange.emit(value);
  }

  onConfirm() {
    this.userAction = 'confirm';
    this.confirm.emit();
    this.emitVisible(false);
  }

  onCancel() {
    this.userAction = 'cancel';
    this.emitVisible(false);
    this.cancel.emit();
  }

  onHide() {
    if (this.visible) {
      this.emitVisible(false);
    }
    if (this.userAction === null) {
      this.closed.emit();
    }
    this.userAction = null;
  }
}
