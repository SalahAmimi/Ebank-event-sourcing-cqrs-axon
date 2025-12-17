// import {  Component,
//   Input,
//   OnChanges,
//   SimpleChanges,
//   ViewChild,
//   AfterViewInit,
//   OnDestroy} from '@angular/core';
// import {BaseChartDirective, NgChartsModule} from 'ng2-charts';
// import { ChartConfiguration, ChartOptions } from 'chart.js';
// import { environment } from '../../environments/environment';
//
// @Component({
//   selector: 'app-account-chart',
//   // imports: [
//   //   BaseChartDirective
//   // ],
//   templateUrl: './account-chart.component.html',
//   standalone: true,
//   imports: [
//     NgChartsModule
//   ],
//   styleUrl: './account-chart.component.css'
// })
// export class AccountChartComponent  implements OnChanges, AfterViewInit, OnDestroy {
//   @Input() accountId!: string;
//
//   @ViewChild(BaseChartDirective)
//   chart!: BaseChartDirective;
//
//   private eventSource?: EventSource;
//
//   ngAfterViewInit(): void {
//     // chart ready
//   }
//
//   ngOnChanges(changes: SimpleChanges): void {
//     if (changes['accountId'] && this.accountId) {
//       this.startSse();
//     }
//   }
//
//   private startSse() {
//     // 🔥 Close previous SSE
//     if (this.eventSource) {
//       this.eventSource.close();
//     }
//
//     // 🔥 Reset chart data
//     this.lineChartData.labels = [];
//     this.lineChartData.datasets[0].data = [];
//
//     this.eventSource = new EventSource(
//       environment.backendHost + `/query/accounts/watch/${this.accountId}`
//     );
//
//     this.eventSource.onmessage = (event) => {
//       const eventData = JSON.parse(event.data);
//
//       this.lineChartData.labels!.push(
//         new Date().toLocaleTimeString()
//       );
//       this.lineChartData.datasets[0].data.push(eventData.amount);
//
//       this.chart.update();
//     };
//
//     this.eventSource.onerror = (err) => {
//       console.error('SSE error', err);
//       this.eventSource?.close();
//     };
//   }
//
//   ngOnDestroy(): void {
//     this.eventSource?.close();
//   }
//
//
//   public lineChartData: {
//     datasets: ({
//       tension: number;
//       borderColor: string;
//       backgroundColor: string;
//       data: any[];
//       label: string;
//       fill: boolean
//     } | { tension: number; borderColor: string; backgroundColor: string; data: any[]; label: string; fill: boolean })[];
//     labels: any[]
//   } = {
//     labels: [],
//     datasets: [
//       {
//         data: [],
//         label: 'Operation',
//         fill: true,
//         tension: 0.5,
//         borderColor: 'black',
//         backgroundColor: 'rgba(255,0,0,0.3)'
//       },
//       {
//         data: [],
//         label: 'React',
//         fill: true,
//         tension: 0.5,
//         borderColor: 'black',
//         backgroundColor: 'rgba(0,255,0,0.3)'
//       }
//     ]
//   };
//
//   public lineChartOptions: { responsive: boolean } = {
//     responsive: true
//   };
//
//   public lineChartLegend = true;
// }

import { Component, OnInit, Input, ViewChild } from '@angular/core';
import { BaseChartDirective, NgChartsModule } from 'ng2-charts';
import { ChartConfiguration, ChartOptions, ChartType } from 'chart.js';
import { environment } from '../../environments/environment';

@Component({
  selector: 'app-account-chart',
  templateUrl: './account-chart.component.html',
  standalone: true,
  imports: [NgChartsModule],
  styleUrls: ['./account-chart.component.css']
})
export class AccountChartComponent implements OnInit {
  @ViewChild(BaseChartDirective, { static: true }) chart!: BaseChartDirective;
  @Input() accountId!: string;

  public lineChartData: ChartConfiguration<'line'>['data'] = {
    labels: [],
    datasets: [
      {
        data: [],
        label: 'Debits',
        fill: true,
        tension: 0.4,
        borderColor: '#dc3545',
        backgroundColor: 'rgba(220,53,69,0.2)',
        pointBackgroundColor: '#dc3545',
        pointBorderColor: '#fff',
        pointRadius: 5
      },
      {
        data: [],
        label: 'Credits',
        fill: true,
        tension: 0.4,
        borderColor: '#198754',
        backgroundColor: 'rgba(25,135,84,0.2)',
        pointBackgroundColor: '#198754',
        pointBorderColor: '#fff',
        pointRadius: 5
      }
    ]
  };

  public lineChartOptions: ChartOptions<'line'> = {
    responsive: true,
    plugins: {
      legend: { position: 'top', labels: { font: { size: 14 } } },
      tooltip: {
        mode: 'index',
        intersect: false,
        callbacks: {
          label: function(context) {
            return `${context.dataset.label}: ${context.formattedValue}`;
          }
        }
      }
    },
    scales: {
      x: {
        title: { display: true, text: 'Date', font: { size: 14 } },
        ticks: { maxRotation: 45, minRotation: 0 }
      },
      y: {
        title: { display: true, text: 'Amount', font: { size: 14 } },
        beginAtZero: true
      }
    }
  };

  public lineChartLegend = true;
  public lineChartPlugins = [];

  ngOnInit(): void {
    if (!this.accountId) return;

    const eventSource = new EventSource(`${environment.backendHost}/query/accounts/watch/${this.accountId}`);
    eventSource.addEventListener('message', (event) => {
      const eventData = JSON.parse(event.data);
      if (eventData.type) {
        this.lineChartData.labels?.push(eventData.date || new Date().toLocaleDateString());
        if (eventData.type === 'DEBIT') {
          this.lineChartData.datasets[0].data.push(eventData.amount);
          this.lineChartData.datasets[1].data.push(null);
        } else {
          this.lineChartData.datasets[1].data.push(eventData.amount);
          this.lineChartData.datasets[0].data.push(null);
        }
        this.chart.update();
      }
    });
  }
}
