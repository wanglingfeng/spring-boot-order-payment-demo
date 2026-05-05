import { ChangeDetectorRef, Component } from '@angular/core';

import { EndpointListComponent } from './components/endpoint-list/endpoint-list.component';
import { JsonPanelComponent } from './components/json-panel/json-panel.component';
import { RequestFormComponent } from './components/request-form/request-form.component';
import { API_ENDPOINTS } from './data/api-endpoints';
import { ApiEndpoint, ApiGroup, ApiRequestPreview, ApiResult } from './models/api-console.models';
import { ApiRunnerService } from './services/api-runner.service';

@Component({
  selector: 'app-root',
  standalone: true,
  imports: [EndpointListComponent, JsonPanelComponent, RequestFormComponent],
  templateUrl: './app.component.html',
  styleUrl: './app.component.css'
})
export class AppComponent {
  readonly endpoints = API_ENDPOINTS;
  activeGroup: ApiGroup = 'client';
  selectedEndpoint = this.endpoints[0];
  requestPreview: ApiRequestPreview | null = null;
  result: ApiResult | null = null;
  loading = false;

  constructor(
    private readonly apiRunner: ApiRunnerService,
    private readonly changeDetectorRef: ChangeDetectorRef
  ) {}

  get visibleEndpoints(): ApiEndpoint[] {
    return this.endpoints.filter((endpoint) => endpoint.group === this.activeGroup);
  }

  get responseMeta(): string {
    if (!this.result) {
      return '';
    }
    return `${this.result.status} ${this.result.statusText} · ${this.result.elapsedMs}ms`;
  }

  switchGroup(group: ApiGroup): void {
    this.activeGroup = group;
    this.selectEndpoint(this.visibleEndpoints[0]);
  }

  selectEndpoint(endpoint: ApiEndpoint): void {
    this.selectedEndpoint = endpoint;
    this.result = null;
    this.requestPreview = null;
  }

  updatePreview(formValue: Record<string, unknown>): void {
    try {
      this.requestPreview = this.apiRunner.createPreview(this.selectedEndpoint, formValue);
    } catch (error) {
      this.requestPreview = {
        method: this.selectedEndpoint.method,
        url: this.selectedEndpoint.path,
        body: {
          message: error instanceof Error ? error.message : 'Invalid request body'
        }
      };
    }
  }

  async sendRequest(formValue: Record<string, unknown>): Promise<void> {
    this.loading = true;
    this.result = null;

    try {
      this.result = await this.apiRunner.send(this.selectedEndpoint, formValue);
    } catch (error) {
      this.result = {
        ok: false,
        status: 0,
        statusText: 'Request failed',
        elapsedMs: 0,
        body: {
          message: error instanceof Error ? error.message : 'Unexpected request error'
        }
      };
    } finally {
      this.loading = false;
      this.changeDetectorRef.detectChanges();
    }
  }
}
