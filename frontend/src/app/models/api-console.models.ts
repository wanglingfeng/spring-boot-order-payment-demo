export type ApiGroup = 'client' | 'admin';

export type HttpMethod = 'GET' | 'POST';

export type FieldType = 'text' | 'number' | 'select' | 'json';

export interface FieldOption {
  label: string;
  value: string;
}

export interface ApiField {
  key: string;
  label: string;
  type: FieldType;
  defaultValue: string | number;
  pathParam?: boolean;
  required?: boolean;
  options?: FieldOption[];
  rows?: number;
}

export interface ApiEndpoint {
  id: string;
  group: ApiGroup;
  name: string;
  method: HttpMethod;
  path: string;
  fields: ApiField[];
  buildBody?: (formValue: Record<string, unknown>) => unknown;
}

export interface ApiRequestPreview {
  method: HttpMethod;
  url: string;
  body: unknown;
}

export interface ApiResult {
  ok: boolean;
  status: number;
  statusText: string;
  elapsedMs: number;
  body: unknown;
}
