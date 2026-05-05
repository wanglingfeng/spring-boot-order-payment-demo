import { Component, Input } from '@angular/core';

@Component({
  selector: 'app-json-panel',
  standalone: true,
  templateUrl: './json-panel.component.html',
  styleUrl: './json-panel.component.css'
})
export class JsonPanelComponent {
  @Input({ required: true }) title = '';
  @Input() value: unknown = null;
  @Input() meta = '';

  get formattedValue(): string {
    if (typeof this.value === 'string') {
      return this.value;
    }
    return JSON.stringify(this.value, null, 2);
  }
}
