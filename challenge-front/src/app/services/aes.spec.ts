import { TestBed } from '@angular/core/testing';

import { Aes } from './aes';

describe('Aes', () => {
  let service: Aes;

  beforeEach(() => {
    TestBed.configureTestingModule({});
    service = TestBed.inject(Aes);
  });

  it('should be created', () => {
    expect(service).toBeTruthy();
  });
});
