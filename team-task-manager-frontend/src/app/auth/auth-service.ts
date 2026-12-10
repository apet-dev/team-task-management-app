import { Inject, Injectable, PLATFORM_ID  } from '@angular/core';
import { isPlatformBrowser } from '@angular/common';
import Keycloak from 'keycloak-js';

@Injectable({ providedIn: 'root' })
export class AuthService {

  private keycloak = new Keycloak({
    url: 'http://localhost:8080',
    realm: 'ttm_realm',
    clientId: 'team-task-client'
  });

 constructor(@Inject(PLATFORM_ID) private platformId: object ) {}

  async init(): Promise<void> {
    if (!isPlatformBrowser(this.platformId)) return;
    await this.keycloak.init({ onLoad: 'check-sso' });
  }

  isAuthenticated(): boolean {
    return !!this.keycloak.authenticated;
  }

  getUsername(): string | undefined {
    if (!this.keycloak.authenticated) return undefined;
    return this.keycloak.tokenParsed?.['preferred_username'] as string | undefined;
  }

  getClientRoles(clientId: string): string[] {
    if (!this.keycloak.authenticated) return [];

    const claims = this.keycloak.tokenParsed as {
      resource_access?: Record<string, { roles?: string[] }>;
    } | undefined;

    return claims?.resource_access?.[clientId]?.roles ?? [];
  }

//   getRoles(): string[] {
//     if (!this.keycloak.authenticated) return [];
//     return this.keycloak.tokenParsed?.['realm_access']?.['roles'] ?? [];
//   }
//
//   getUserRole(): 'ASSIGNER' | 'ASSIGNEE' | null {
//     const roles = this.getRoles();
//     if (roles.includes('ASSIGNER')) return 'ASSIGNER';
//     if (roles.includes('ASSIGNEE')) return 'ASSIGNEE';
//     return null;
//   }

//   getUserRole(): string[] {
//     const roleAssigner = this.auth.getRoles().includes('ASSIGNER');
//     const roleAssignee = this.auth.getRoles().includes('ASSIGNEE');
//     if (roleAssigner) {
//       return roleAssigner;
//     } else {
//       return roleAssignee;
//     }
//   }

// this.keycloak.realmAccess?.roles ?? [];
//   getUserRole(): string | undefined {
//     if (!this.keycloak.authenticated) return undefined;
//     return this.keycloak.tokenParsed?.['preferred_username'] as string | undefined;
//   }

  async updateToken(): Promise<void> {
   if (!this.keycloak.authenticated) {
     return; // No signed-in session to refresh
   }
   await this.keycloak.updateToken(30);
  }

  login(): Promise<void> {
    if (!isPlatformBrowser(this.platformId)) {
      return Promise.resolve();
    }
    return this.keycloak.login({
      redirectUri: window.location.origin,
    });
  }

  logout() {
    return this.keycloak.logout({
      redirectUri: window.location.origin
    });
  }

  async accessToken(): Promise<string> {
    await this.keycloak.updateToken(30);
    return this.keycloak.token ?? '';
  }
}
