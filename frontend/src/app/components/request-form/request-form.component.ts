import { Component, EventEmitter, Input, OnChanges, OnDestroy, Output, SimpleChanges } from '@angular/core';
import { FormControl, FormGroup, ReactiveFormsModule, Validators } from '@angular/forms';
import { Subscription } from 'rxjs';

import { ApiEndpoint } from '../../models/api-console.models';

@Component({
  selector: 'app-request-form',
  standalone: true,
  imports: [ReactiveFormsModule],
  templateUrl: './request-form.component.html',
  styleUrl: './request-form.component.css'
})
export class RequestFormComponent implements OnChanges, OnDestroy {
  @Input({ required: true }) endpoint!: ApiEndpoint;
  @Output() formValueChanged = new EventEmitter<Record<string, unknown>>();
  @Output() submitted = new EventEmitter<Record<string, unknown>>();

  form = new FormGroup<Record<string, FormControl<string | number>>>({});
  private valueChangesSubscription?: Subscription;

  ngOnChanges(changes: SimpleChanges): void {
    if (changes['endpoint']) {
      this.buildForm();
    }
  }

  submit(): void {
    if (this.form.invalid) {
      this.form.markAllAsTouched();
      return;
    }
    this.submitted.emit(this.form.getRawValue());
  }

  reset(): void {
    this.buildForm();
  }

  control(key: string): FormControl<string | number> {
    return this.form.controls[key];
  }

  private buildForm(): void {
    this.valueChangesSubscription?.unsubscribe();
    const controls = this.endpoint.fields.reduce<Record<string, FormControl<string | number>>>((group, field) => {
      group[field.key] = new FormControl(field.defaultValue, {
        nonNullable: true,
        validators: field.required ? [Validators.required] : []
      });
      return group;
    }, {});
    this.form = new FormGroup(controls);
    this.valueChangesSubscription = this.form.valueChanges.subscribe(() => this.formValueChanged.emit(this.form.getRawValue()));
    queueMicrotask(() => this.formValueChanged.emit(this.form.getRawValue()));
  }

  ngOnDestroy(): void {
    this.valueChangesSubscription?.unsubscribe();
  }
}
