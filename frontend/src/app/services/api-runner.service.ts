import { Injectable } from '@angular/core';

import { ApiEndpoint, ApiRequestPreview, ApiResult } from '../models/api-console.models';

@Injectable({ providedIn: 'root' })
export class ApiRunnerService {
  private readonly requestTimeoutMs = 10000;

  createPreview(endpoint: ApiEndpoint, formValue: Record<string, unknown>): ApiRequestPreview {
    return {
      method: endpoint.method,
      url: this.createUrl(endpoint, formValue),
      body: this.createBody(endpoint, formValue)
    };
  }

  async send(endpoint: ApiEndpoint, formValue: Record<string, unknown>): Promise<ApiResult> {
    const start = performance.now();
    let preview: ApiRequestPreview;

    try {
      preview = this.createPreview(endpoint, formValue);
    } catch (error) {
      return this.toBuildErrorResult(error, start);
    }

    const controller = new AbortController();
    const timeoutId = window.setTimeout(() => controller.abort(), this.requestTimeoutMs);

    try {
      const response = await fetch(preview.url, {
        method: preview.method,
        headers: preview.method === 'GET' ? undefined : { 'Content-Type': 'application/json' },
        body: preview.method === 'GET' ? undefined : JSON.stringify(preview.body),
        signal: controller.signal
      });
      return await this.toResult(response, start);
    } catch (error) {
      return this.toErrorResult(error, start);
    } finally {
      window.clearTimeout(timeoutId);
    }
  }

  private createUrl(endpoint: ApiEndpoint, formValue: Record<string, unknown>): string {
    return endpoint.fields
      .filter((field) => field.pathParam)
      .reduce((path, field) => path.replace(`{${field.key}}`, encodeURIComponent(String(formValue[field.key]))), endpoint.path);
  }

  private createBody(endpoint: ApiEndpoint, formValue: Record<string, unknown>): unknown {
    if (endpoint.method === 'GET') {
      return null;
    }
    if (endpoint.buildBody) {
      return endpoint.buildBody(formValue);
    }
    return endpoint.fields
      .filter((field) => !field.pathParam)
      .reduce<Record<string, unknown>>((body, field) => {
        body[field.key] = formValue[field.key];
        return body;
      }, {});
  }

  private async toResult(response: Response, start: number): Promise<ApiResult> {
    return {
      ok: response.ok,
      status: response.status,
      statusText: response.statusText,
      elapsedMs: Math.round(performance.now() - start),
      body: await this.parseBody(response)
    };
  }

  private toErrorResult(error: unknown, start: number): ApiResult {
    return {
      ok: false,
      status: 0,
      statusText: 'Request failed',
      elapsedMs: Math.round(performance.now() - start),
      body: {
        message: error instanceof Error ? error.message : 'Request timed out or failed'
      }
    };
  }

  private toBuildErrorResult(error: unknown, start: number): ApiResult {
    return {
      ok: false,
      status: 0,
      statusText: 'Request build failed',
      elapsedMs: Math.round(performance.now() - start),
      body: {
        message: error instanceof Error ? error.message : 'Invalid request body'
      }
    };
  }

  private async parseBody(response: Response): Promise<unknown> {
    const text = await response.text();

    if (!text) {
      return null;
    }

    try {
      return JSON.parse(text);
    } catch {
      return text;
    }
  }
}
