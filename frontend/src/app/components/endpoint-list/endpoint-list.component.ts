import { Component, EventEmitter, Input, Output } from '@angular/core';

import { ApiEndpoint } from '../../models/api-console.models';

@Component({
  selector: 'app-endpoint-list',
  standalone: true,
  templateUrl: './endpoint-list.component.html',
  styleUrl: './endpoint-list.component.css'
})
export class EndpointListComponent {
  @Input({ required: true }) endpoints: ApiEndpoint[] = [];
  @Input({ required: true }) selectedId = '';
  @Output() endpointSelected = new EventEmitter<ApiEndpoint>();

  selectEndpoint(endpoint: ApiEndpoint): void {
    this.endpointSelected.emit(endpoint);
  }
}
