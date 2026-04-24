import { ComponentFixture, TestBed } from '@angular/core/testing';

import { VideoConnectComponent } from './video-connect';

describe('VideoConnect', () => {
  let component: VideoConnectComponent;
  let fixture: ComponentFixture<VideoConnectComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [VideoConnectComponent],
    }).compileComponents();

    fixture = TestBed.createComponent(VideoConnectComponent);
    component = fixture.componentInstance;
    await fixture.whenStable();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
